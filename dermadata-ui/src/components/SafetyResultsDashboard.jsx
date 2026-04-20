import { useState, useRef } from 'react';
import { PieChart, Pie, Cell, ResponsiveContainer, BarChart, Bar, XAxis, YAxis, Tooltip as ReTooltip, ReferenceLine, LabelList } from 'recharts';
import {
    Shield, AlertTriangle, XCircle, CheckCircle, Beaker, Brain, Search,
    Download, Flag, Ban, FlaskConical, TriangleAlert, ListChecks, X,
    Info, ChevronDown, ChevronUp, Tag, Skull, Save, Loader2
} from 'lucide-react';
import { saveReport } from '../services/api';
import html2canvas from 'html2canvas';

/* ══════════════════════════════════════ Constants ══════════════════════════════════════ */
const SCORE_COLORS = {
    SAFE:    { main: '#10b981', light: '#34d399', bg: 'rgba(16,185,129,0.1)',  ring: 'rgba(16,185,129,0.25)' },
    CAUTION: { main: '#f59e0b', light: '#fbbf24', bg: 'rgba(245,158,11,0.1)', ring: 'rgba(245,158,11,0.25)' },
    DANGER:  { main: '#ef4444', light: '#f87171', bg: 'rgba(239,68,68,0.1)',  ring: 'rgba(239,68,68,0.25)' },
};

const SHIMMER_CSS = `
  @keyframes shimmer {
    0% { transform: translateX(-100%); }
    100% { transform: translateX(100%); }
  }
  @keyframes heartbeat {
    0%, 100% { transform: scale(1); }
    50% { transform: scale(1.05); }
  }
`;

const STATUS_CONFIG = {
    SAFE:          { badge: 'bg-emerald-500/15 text-emerald-400 border-emerald-500/25', icon: CheckCircle, label: 'SAFE',         description: 'No regulatory concerns. Approved and safe within standard usage.' },
    RESTRICTED:    { badge: 'bg-amber-500/15 text-amber-400 border-amber-500/25',      icon: AlertTriangle, label: 'RESTRICTED',  description: 'Legal but subject to Annex III concentration limits.' },
    EXCEEDED:      { badge: 'bg-red-500/15 text-red-400 border-red-500/25',             icon: XCircle, label: 'EXCEEDED',          description: 'Detected concentration exceeds the EU safety threshold.' },
    PROHIBITED:    { badge: 'bg-red-500/25 text-red-300 border-red-500/40',             icon: Ban, label: 'PROHIBITED',            description: 'Banned from all cosmetic products under EU Annex II.' },
    NOT_REGULATED: { badge: 'bg-neutral-500/15 text-yellow-500 border-neutral-500/25',  icon: TriangleAlert, label: 'NOT REGULATED', description: 'Not found in EU CosIng database. Safety unknown.' },
};

const STAT_MODAL_INFO = {
    Total:      { title: '🧪 Total Ingredients',      color: '#10b981', body: 'Total count of unique chemical ingredients identified and normalised from your input. Each ingredient is individually cross-referenced against the EU CosIng regulation database.' },
    Flagged:    { title: '🚩 Flagged Ingredients',     color: '#f59e0b', body: 'An ingredient is "Flagged" if it is Restricted (has a concentration cap), Prohibited (banned), or Not Regulated (unknown safety). Flagged does NOT always mean dangerous — a Restricted ingredient within its legal limit is compliant.' },
    Exceeded:   { title: '⛔ Exceeded Limit',          color: '#ef4444', body: 'These are Restricted ingredients where the detected concentration is HIGHER than the EU legal limit. Each exceeded ingredient incurs -10 points. This is a serious compliance failure.' },
    Violations: { title: '⚠️ Combination Violations', color: '#a855f7', body: 'Occurs when two individually-safe ingredients become harmful together. E.g., SLS disrupts the skin barrier, causing MIT to penetrate deeper and trigger allergic reactions. Each violation costs -5 points.' },
};

const CATEGORY_CHART_DATA = [
    { name: 'DANGER\n0 – 40',  range: 40, fill: '#ef4444' },
    { name: 'CAUTION\n41 – 70', range: 30, fill: '#f59e0b' },
    { name: 'SAFE\n71 – 100',  range: 30, fill: '#10b981' },
];

/* ══════════════════════════════════════ Main Component ══════════════════════════════════════ */
export default function SafetyResultsDashboard({ report, onBack }) {
    const [searchQuery, setSearchQuery]   = useState('');
    const [statModal, setStatModal]       = useState(null);
    const [showScoreEx, setShowScoreEx]   = useState(false);
    const [saving, setSaving]             = useState(false);
    const [saveStatus, setSaveStatus]     = useState(null); // 'success', 'error', 'capturing', 'saving', 'fallback', null
    const dashboardRef                    = useRef(null);

    if (!report) return null;

    const handleSave = async () => {
        setSaving(true);
        setSaveStatus('capturing');
        try {
            // Capture screenshot with lower quality to avoid payload issues
            let screenshotData = null;
            if (dashboardRef.current) {
                try {
                    const canvas = await html2canvas(dashboardRef.current, {
                        backgroundColor: '#000000',
                        scale: 0.7, // Lower scale for better reliability
                        useCORS: true,
                        logging: false,
                        allowTaint: true,
                    });
                    screenshotData = canvas.toDataURL('image/jpeg', 0.6); // JPEG is much smaller than PNG
                } catch (ssErr) {
                    console.warn("Screenshot capture failed, will save text only", ssErr);
                }
            }

            setSaveStatus('saving');
            try {
                await saveReport({
                    ...report,
                    productName: report.predictedBrand || `${report.productType} Analysis`,
                    screenshotData,
                });
                setSaveStatus('success');
            } catch (saveErr) {
                console.error("Save with screenshot failed, trying text-only fallback", saveErr);
                setSaveStatus('fallback');
                // Fallback: Save without screenshot
                await saveReport({
                    ...report,
                    productName: report.predictedBrand || `${report.productType} Analysis`,
                    screenshotData: null,
                });
                setSaveStatus('success');
            }
            
            setTimeout(() => setSaveStatus(null), 3000);
        } catch (error) {
            console.error("Failed to save report even in fallback", error);
            setSaveStatus('error');
        } finally {
            setSaving(false);
        }
    };

    const handleSaveMinimal = async () => {
        setSaving(true);
        setSaveStatus('saving');
        try {
            await saveReport({
                ...report,
                productName: report.predictedBrand || `${report.productType} Analysis`,
                screenshotData: null,
            });
            setSaveStatus('success');
            setTimeout(() => setSaveStatus(null), 3000);
        } catch (error) {
            console.error("Failed to save minimal report", error);
            setSaveStatus('error');
        } finally {
            setSaving(false);
        }
    };

    const colors = SCORE_COLORS[report.scoreCategory] || SCORE_COLORS.CAUTION;
    const gaugeData = [
        { name: 'Score', value: report.safetyScore || 0 },
        { name: 'Remaining', value: 100 - (report.safetyScore || 0) },
    ];
    
    // Ensure arrays exist before filtering/mapping
    const ingredientResults = report.ingredientResults || [];
    const combinationWarnings = report.combinationWarnings || [];
    const llmInsights = report.llmInsights || [];

    const filteredIngredients = ingredientResults.filter(ing =>
        ing?.inciName?.toLowerCase().includes(searchQuery.toLowerCase())
    );

    const handleDownload = () => {
        const lines = [
            `DermaData Compliance Report`,
            `Product Type: ${report.productType}`,
            `Safety Score: ${report.safetyScore}/100 (${report.scoreCategory})`,
            `Brand Affinity: ${report.predictedBrand || 'N/A'}`,
            `Analyzed: ${new Date(report.analyzedAt).toLocaleString()}`,
            ``,
            `Total: ${report.totalIngredients} | Flagged: ${report.flaggedIngredients} | Prohibited: ${report.prohibitedCount} | Exceeded: ${report.exceededCount} | Violations: ${report.combinationViolations}`,
            ``, report.scoreExplanation || '', ``,
            `--- Ingredient Breakdown ---`,
            ...report.ingredientResults.map(i =>
                `${i.inciName} | Detected: ${i.detectedConcentration ?? '-'}% | EU Max: ${i.euMaxConcentration ?? 'No Limit'} | Status: ${i.status} | Penalty: -${i.penaltyPoints}${i.sideEffects ? ' | Disadvantages: ' + i.sideEffects : ''}`
            ),
        ];
        if (report.combinationWarnings?.length) {
            lines.push('', '--- Combination Warnings ---');
            report.combinationWarnings.forEach(w => lines.push(`${w.ingredientA} × ${w.ingredientB}: ${w.explanation} (-${w.penaltyPoints} pts)`));
        }
        const blob = new Blob([lines.join('\n')], { type: 'text/plain' });
        const url  = URL.createObjectURL(blob);
        const a    = document.createElement('a');
        a.href = url;
        a.download = `dermadata-report-${report.productType.toLowerCase()}-${report.safetyScore}.txt`;
        a.click();
        URL.revokeObjectURL(url);
    };

    return (
        <div className="space-y-6" ref={dashboardRef}>
            {/* ── Top Bar ── */}
            <div className="flex items-center justify-between animate-fade-in-up">
                <p className="text-neutral-400 text-sm font-medium">DermaData – Cosmetic Ingredient Safety Analyzer</p>
                <div className="flex items-center gap-4">
                    <button 
                        onClick={handleSave} 
                        disabled={saving || saveStatus === 'success'}
                        className={`flex items-center gap-2 px-4 py-1.5 rounded-lg border transition-all text-xs font-bold whitespace-nowrap
                            ${saveStatus === 'success' 
                                ? 'bg-emerald-500/10 border-emerald-500/30 text-emerald-400 cursor-default' 
                                : saveStatus === 'error'
                                ? 'bg-red-500/10 border-red-500/30 text-red-400'
                                : saveStatus === 'capturing'
                                ? 'bg-cyan-500/10 border-cyan-500/30 text-cyan-400 cursor-wait'
                                : saveStatus === 'saving'
                                ? 'bg-blue-500/10 border-blue-500/30 text-blue-400 cursor-wait'
                                : saveStatus === 'fallback'
                                ? 'bg-amber-500/10 border-amber-500/30 text-amber-400 cursor-wait'
                                : 'bg-white/5 border-white/10 text-neutral-400 hover:bg-white/10 cursor-pointer'
                            }`}
                    >
                        {saving ? <Loader2 className="w-3.5 h-3.5 animate-spin" /> : <Save className="w-3.5 h-3.5" />}
                        {saveStatus === 'success' ? 'REPORT SAVED' 
                            : saveStatus === 'error' ? 'RETRY SAVE' 
                            : saveStatus === 'capturing' ? 'CAPTURING…'
                            : saveStatus === 'saving' ? 'SAVING…'
                            : saveStatus === 'fallback' ? 'RETRYING (TEXT ONLY)…'
                            : 'SAVE WITH SCREENSHOT'}
                    </button>

                    <button 
                        onClick={handleSaveMinimal} 
                        disabled={saving || saveStatus === 'success'}
                        className="flex items-center gap-2 px-4 py-1.5 rounded-lg bg-white/5 border border-white/10 text-neutral-400 hover:bg-neutral-100 hover:text-black transition-all text-xs font-bold whitespace-nowrap cursor-pointer"
                    >
                        <ListChecks className="w-3.5 h-3.5" /> SAVE TEXT ONLY
                    </button>

                    <button onClick={onBack} className="flex items-center gap-2 text-emerald-400 hover:text-emerald-300 transition-colors cursor-pointer text-sm font-bold">New Analysis (+)</button>
                </div>
            </div>

            {/* ════ PROHIBITED WARNING BANNER ════ */}
            {report.hardCapApplied && (
                <div className="bg-red-500/20 border border-red-500/40 rounded-xl p-4 flex items-center justify-center gap-3 animate-fade-in-up shadow-[0_0_20px_rgba(239,68,68,0.15)]">
                    <TriangleAlert className="w-6 h-6 text-red-400 animate-pulse" />
                    <p className="text-white font-black tracking-wide">⛔ AUTOMATIC DANGER — Prohibited substance detected</p>
                    <span className="text-red-300 text-xs font-bold border border-red-500/30 rounded-full px-2 py-0.5 ml-2">{report.overrideReason}</span>
                </div>
            )}

            {/* ════ SCORE + CHART ROW ════ */}
            <div className="grid grid-cols-1 xl:grid-cols-[1fr_340px] gap-5 animate-fade-in-up" style={{ animationDelay: '50ms' }}>

                {/* ── Score Card ── */}
                <div className="glass-card p-8">
                    <div className="flex flex-col lg:flex-row items-center gap-8">
                        {/* Gauge */}
                        <div className="relative w-48 h-48 flex-shrink-0">
                            <div className="absolute inset-0 rounded-full" style={{ boxShadow: `0 0 40px ${colors.ring}, inset 0 0 20px ${colors.ring}` }} />
                            <ResponsiveContainer width="100%" height="100%">
                                <PieChart>
                                    <Pie data={gaugeData} cx="50%" cy="50%" startAngle={90} endAngle={-270} innerRadius={64} outerRadius={84} paddingAngle={0} dataKey="value" stroke="none" cornerRadius={6}>
                                        <Cell fill={colors.main} /><Cell fill="rgba(255,255,255,0.03)" />
                                    </Pie>
                                </PieChart>
                            </ResponsiveContainer>
                            <div className="absolute inset-0 flex flex-col items-center justify-center">
                                <span className="text-5xl font-black" style={{ color: colors.light }}>{report.safetyScore}</span>
                                <span className="text-neutral-600 text-[10px] font-bold tracking-[0.2em] uppercase mt-0.5">out of 100</span>
                            </div>
                        </div>

                        {/* Info */}
                        <div className="flex-1 text-center lg:text-left space-y-2">
                            <div className="flex items-center gap-3 justify-center lg:justify-start">
                                <CheckCircle className="w-5 h-5" style={{ color: colors.light }} />
                                <span className="text-sm font-black uppercase tracking-[0.15em]" style={{ color: colors.light }}>{report.scoreCategory}</span>
                            </div>
                            <h2 className="text-2xl font-bold text-neutral-100">Safety Score: <span style={{ color: colors.light }}>{report.safetyScore || 0}</span></h2>
                            <p className="text-neutral-500 text-sm">
                                <span className="text-neutral-300 font-semibold">{report.productType || 'Unknown Product'}</span>
                                <span className="mx-2 text-neutral-700">·</span>{report.analyzedAt ? new Date(report.analyzedAt).toLocaleString() : 'N/A'}
                            </p>
                            <p className="text-neutral-500 text-xs">
                                Total <span className="text-neutral-300 font-bold">{report.totalIngredients}</span>
                                <span className="mx-1.5 text-neutral-700">·</span>Flagged <span className="text-amber-400 font-bold">{report.flaggedIngredients}</span>
                                <span className="mx-1.5 text-neutral-700">·</span>Prohibited <span className="text-red-400 font-bold">{report.prohibitedCount}</span>
                                <span className="mx-1.5 text-neutral-700">·</span>Exceeded <span className="text-red-400 font-bold">{report.exceededCount}</span>
                                <span className="mx-1.5 text-neutral-700">·</span>Violations <span className="text-purple-400 font-bold">{report.combinationViolations}</span>
                            </p>

                            {report.predictedBrand && (
                                <div className="mt-4 pt-1">
                                    <span className="text-[10px] uppercase tracking-[0.2em] text-neutral-500 font-black block mb-2">Predictive Logic Brand Affinity</span>
                                    <div className="inline-flex items-center gap-2.5 px-4 py-1.5 bg-white/[0.03] border border-emerald-500/30 rounded-full shadow-[0_0_15px_rgba(16,185,129,0.1)] hover:bg-white/[0.05] transition-all">
                                        <div className="w-2 h-2 bg-emerald-400 rounded-full animate-pulse shadow-[0_0_8px_#34d399]" />
                                        <span className="text-xs font-black bg-gradient-to-r from-emerald-300 to-cyan-300 bg-clip-text text-transparent uppercase tracking-wider">
                                            {report.predictedBrand}
                                        </span>
                                    </div>
                                </div>
                            )}

                            {report.scoreExplanation && (
                                <div className="pt-1">
                                    <button onClick={() => setShowScoreEx(v => !v)} className="flex items-center gap-1.5 text-xs text-cyan-400 hover:text-cyan-300 transition-colors cursor-pointer font-semibold">
                                        <Info className="w-3.5 h-3.5" />
                                        {showScoreEx ? 'Hide' : 'Why is the score'} {report.safetyScore}?
                                        {showScoreEx ? <ChevronUp className="w-3 h-3" /> : <ChevronDown className="w-3 h-3" />}
                                    </button>
                                    {showScoreEx && (
                                        <div className="mt-2 bg-neutral-900/80 border border-white/10 rounded-xl p-4 text-xs text-neutral-300 whitespace-pre-line leading-relaxed animate-fade-in-up">{report.scoreExplanation}</div>
                                    )}
                                </div>
                            )}
                        </div>

                        {/* Stat Cards */}
                        <div className="grid grid-cols-2 gap-3 flex-shrink-0">
                            <StatCard icon={<ListChecks className="w-5 h-5" />} label="Total"      value={report.totalIngredients}     color="#10b981" onClick={() => setStatModal('Total')} />
                            <StatCard icon={<Flag       className="w-5 h-5" />} label="Flagged"    value={report.flaggedIngredients}   color="#f59e0b" onClick={() => setStatModal('Flagged')} />
                            <StatCard icon={<Ban        className="w-5 h-5" />} label="Exceeded"   value={report.exceededCount}        color="#ef4444" onClick={() => setStatModal('Exceeded')} />
                            <StatCard icon={<TriangleAlert className="w-5 h-5" />} label="Violations" value={report.combinationViolations} color="#a855f7" onClick={() => setStatModal('Violations')} />
                        </div>
                    </div>
                </div>

                {/* ── Score Category Chart (Redesigned for No Overlap) ── */}
                <div className="glass-card p-6 flex flex-col">
                    <h3 className="text-sm font-black text-neutral-200 flex items-center gap-2 mb-6">
                        <Shield className="w-4 h-4 text-cyan-400" /> Compliance Zones & Risk
                    </h3>
                    
                    <div className="flex-1 grid grid-cols-1 gap-8">
                        {/* Unified Zone Bar */}
                        <div className="space-y-4 px-2">
                             <div className="flex justify-between text-[10px] font-black text-neutral-500 uppercase tracking-widest mb-1">
                                <span>Danger Zone</span>
                                <span>Caution</span>
                                <span>Safe Zone</span>
                             </div>
                             
                             <div className="relative h-6 w-full rounded-full overflow-hidden flex shadow-[inset_0_2px_4px_rgba(0,0,0,0.3)] bg-neutral-900/50 border border-white/5">
                                <div className="h-full bg-red-500/80 flex items-center justify-center text-[9px] font-black text-white/90" style={{ width: '40%' }}>DANGER</div>
                                <div className="h-full bg-amber-500/80 border-x border-white/10 flex items-center justify-center text-[9px] font-black text-white/90" style={{ width: '30%' }}>CAUTION</div>
                                <div className="h-full bg-emerald-500/80 flex items-center justify-center text-[9px] font-black text-white/90" style={{ width: '30%' }}>SAFE</div>
                                
                                {/* Score Indicator Pointer */}
                                <div 
                                    className="absolute top-0 bottom-0 w-1 bg-white shadow-[0_0_15px_#fff] z-10 transition-all duration-1000 ease-out"
                                    style={{ left: `${report.safetyScore}%` }}
                                >
                                    <div className="absolute top-[-12px] left-1/2 -translate-x-1/2 bg-white text-black text-[10px] font-black px-1.5 py-0.5 rounded shadow-lg border border-white/20">
                                        {report.safetyScore}
                                    </div>
                                    <div className="absolute bottom-[-6px] left-1/2 -translate-x-1/2 w-2 h-2 bg-white rotate-45 border border-white/20" />
                                </div>
                             </div>
                             
                             <div className="flex justify-between text-[9px] font-bold text-neutral-600 px-1">
                                <span>0</span>
                                <span>40</span>
                                <span>70</span>
                                <span>100</span>
                             </div>
                        </div>

                        {/* Penalty Breakdown (Minor adjustment) */}
                        <div className="flex items-center gap-4 bg-white/[0.02] rounded-xl p-3 border border-white/5">
                            <div className="w-24 h-24 relative flex-shrink-0">
                                <ResponsiveContainer width="100%" height="100%">
                                    <PieChart>
                                        <Pie
                                            data={[
                                                { name: 'Regulation', value: (report.ingredientResults || []).reduce((acc, ing) => acc + (ing.status === 'PROHIBITED' || ing.status === 'EXCEEDED' ? ing.penaltyPoints : 0), 0), fill: '#ef4444' },
                                                { name: 'Combinations', value: (report.combinationWarnings || []).reduce((acc, w) => acc + w.penaltyPoints, 0), fill: '#a855f7' },
                                                { name: 'Safety Gap', value: 100 - (report.safetyScore || 0), fill: 'rgba(255,255,255,0.05)' }
                                            ].filter(d => d.value > 0)}
                                            innerRadius={32} outerRadius={42} paddingAngle={4} dataKey="value"
                                            stroke="none"
                                        >
                                            <Cell fill="#ef4444" /><Cell fill="#a855f7" /><Cell fill="rgba(255,255,255,0.05)" />
                                        </Pie>
                                        <ReTooltip contentStyle={{ background: '#111', border: '1px solid rgba(255,255,255,0.1)', fontSize: '10px', borderRadius: '8px', color: '#fff' }} />
                                    </PieChart>
                                </ResponsiveContainer>
                                <div className="absolute inset-0 flex flex-col items-center justify-center pointer-events-none">
                                    <span className="text-[10px] font-black text-neutral-500 uppercase leading-none">Risk</span>
                                    <span className="text-[8px] font-bold text-neutral-700 leading-none mt-0.5">Ratio</span>
                                </div>
                            </div>
                            <div className="flex-1 space-y-2">
                                <p className="text-[10px] font-bold text-neutral-400 uppercase tracking-widest border-b border-white/5 pb-1 mb-2">Penalty Sources</p>
                                <div className="grid grid-cols-1 gap-2">
                                    <div className="flex items-center justify-between">
                                        <div className="flex items-center gap-2 text-[10px] text-neutral-500">
                                            <div className="w-2 h-2 rounded-full bg-red-500" /> Regulation
                                        </div>
                                        <span className="text-[10px] font-bold text-red-400">-{ (report.ingredientResults || []).reduce((acc, ing) => acc + (ing.status === 'PROHIBITED' || ing.status === 'EXCEEDED' ? ing.penaltyPoints : 0), 0)}</span>
                                    </div>
                                    <div className="flex items-center justify-between">
                                        <div className="flex items-center gap-2 text-[10px] text-neutral-500">
                                            <div className="w-2 h-2 rounded-full bg-purple-500" /> Combinations
                                        </div>
                                        <span className="text-[10px] font-bold text-purple-400">-{ (report.combinationWarnings || []).reduce((acc, w) => acc + w.penaltyPoints, 0)}</span>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            {/* ════ INGREDIENT BREAKDOWN ════ */}
            <div className="glass-card overflow-hidden animate-fade-in-up" style={{ animationDelay: '150ms' }}>
                <div className="px-6 py-4 border-b border-white/[0.05] flex items-center justify-between flex-wrap gap-3">
                    <h3 className="text-sm font-black text-neutral-200 flex items-center gap-2"><Beaker className="w-4 h-4 text-emerald-400" /> Ingredient Breakdown</h3>
                    <div className="flex items-center gap-3">
                        <div className="relative">
                            <Search className="w-3.5 h-3.5 text-neutral-600 absolute left-3 top-1/2 -translate-y-1/2" />
                            <input type="text" value={searchQuery} onChange={e => setSearchQuery(e.target.value)} placeholder="Search..."
                                className="bg-white/[0.03] border border-white/[0.05] rounded-lg pl-8 pr-3 py-1.5 text-xs text-neutral-300 placeholder-neutral-600 focus:outline-none focus:border-emerald-500/30 w-40" />
                        </div>
                        <button onClick={handleDownload} className="flex items-center gap-1.5 px-3 py-1.5 rounded-lg bg-white/[0.03] border border-white/[0.05] text-neutral-400 text-xs font-semibold hover:bg-white/[0.06] transition-all cursor-pointer">
                            <Download className="w-3.5 h-3.5" /> Download Report
                        </button>
                    </div>
                </div>

                {/* Table Header */}
                <div className="grid grid-cols-[1.5fr_80px_80px_130px_1fr_1fr_1fr_60px] gap-2 px-6 py-3 text-[11px] font-bold text-neutral-500 uppercase tracking-wider border-b border-white/[0.04]">
                    <span>Name</span><span className="text-center">Detected %</span><span className="text-center">EU Max %</span>
                    <span className="text-center">Status</span><span>Advantages</span><span>Green Alternatives</span>
                    <span>Disadvantages / Side Effects</span><span className="text-center">Penalty</span>
                </div>

                {/* Rows */}
                <div className="divide-y divide-white/[0.03] max-h-[600px] overflow-y-auto custom-scrollbar">
                    {filteredIngredients.map((ing, index) => {
                        const config     = STATUS_CONFIG[ing.status] || STATUS_CONFIG.NOT_REGULATED;
                        const StatusIcon = config.icon;
                        const isExceeded = ing.status === 'EXCEEDED';
                        const hasSideEffects = ing.sideEffects && (ing.status === 'PROHIBITED' || ing.status === 'RESTRICTED' || ing.status === 'EXCEEDED');
                        return (
                            <div key={index} className={`grid grid-cols-[1.5fr_80px_80px_130px_1fr_1fr_1fr_60px] gap-2 px-6 py-4 items-center hover:bg-white/[0.015] transition-colors ${isExceeded ? 'bg-red-500/[0.02]' : ''}`}>
                                <div className="flex items-center gap-2">
                                    <FlaskConical className={`w-3.5 h-3.5 flex-shrink-0 ${isExceeded ? 'text-red-400' : 'text-neutral-600'}`} />
                                    <span className={`text-sm font-medium truncate ${isExceeded ? 'text-red-200' : 'text-neutral-200'}`}>{ing.inciName}</span>
                                </div>
                                <span className={`text-center font-mono text-xs ${isExceeded ? 'text-red-400 font-bold' : 'text-neutral-400'}`}>
                                    {ing.detectedConcentration != null ? `${ing.detectedConcentration}%` : '—'}
                                </span>
                                <span className={`text-center font-mono text-[10px] ${isExceeded ? 'text-red-400 font-bold' : 'text-neutral-400'}`} 
                                      title={ing.euMaxConcentration ? `Legal threshold: ${ing.regulationRef || 'EU Annex III/V'}` : 'Generally Recognized as Safe (GRAS)'}>
                                    {ing.euMaxConcentration != null && ing.euMaxConcentration < 100 
                                        ? `${ing.euMaxConcentration}%` 
                                        : 'Unrestricted'}
                                </span>
                                <div className="flex justify-center">
                                    <span className={`inline-flex items-center gap-1 px-2.5 py-1 rounded-full text-[10px] font-bold border shadow-sm cursor-help ${config.badge} ${isExceeded ? 'animate-pulse border-red-500/50' : ''}`} title={config.description}>
                                        <StatusIcon className="w-3 h-3" />{config.label}
                                    </span>
                                </div>
                                <div className="text-neutral-400 text-[11px] leading-snug line-clamp-2" title={ing.advantages}>
                                    {ing.advantages || "Functional component used for formulation stability."}
                                </div>
                                <div className="text-emerald-400/80 text-[11px] font-medium leading-snug line-clamp-2" title={ing.safeAlternatives}>
                                    {ing.safeAlternatives || "Standard industry alternatives: Vitamin E or Glycerin."}
                                </div>
                                <div className="text-[11px] leading-snug line-clamp-2" title={ing.sideEffects}>
                                    <span className={`${(ing.status === 'PROHIBITED' || ing.status === 'EXCEEDED') ? 'text-red-400/80 font-bold' : 'text-neutral-400'} flex items-start gap-1`}>
                                        {(ing.status === 'PROHIBITED' || ing.status === 'EXCEEDED') && <Skull className="w-3 h-3 flex-shrink-0 mt-0.5" />}
                                        {ing.sideEffects || "Safe for cosmetic use within standard regulatory concentrations. No acute safety issues identified."}
                                    </span>
                                </div>
                                <span className="text-center">
                                    {ing.penaltyPoints > 0 ? <span className="text-red-400 font-black text-xs">-{ing.penaltyPoints}</span> : <span className="text-neutral-700 text-xs">0</span>}
                                </span>
                            </div>
                        );
                    })}
                </div>
            </div>

            {/* ════ COMBINATION WARNINGS ════ */}
            {report.combinationWarnings?.length > 0 && (
                <div className="glass-card p-6 animate-fade-in-up" style={{ animationDelay: '250ms' }}>
                    <h3 className="text-sm font-black text-neutral-200 flex items-center gap-2 mb-5">
                        <AlertTriangle className="w-4 h-4 text-amber-400" /> Combination Warnings
                        <span className="text-xs font-normal bg-amber-500/10 text-amber-400 px-2 py-0.5 rounded-full border border-amber-500/20">{report.combinationWarnings.length}</span>
                    </h3>
                    <div className="space-y-3">
                        {report.combinationWarnings.map((w, i) => (
                            <div key={i} className="bg-amber-500/[0.03] border border-amber-500/10 rounded-xl p-4 flex items-start gap-3">
                                <AlertTriangle className="w-4 h-4 text-amber-500 flex-shrink-0 mt-0.5" />
                                <div className="flex-1 min-w-0">
                                    <div className="flex items-center gap-2 mb-1.5 flex-wrap">
                                        <span className="font-bold text-sm text-amber-300">{w.ingredientA}</span>
                                        <span className="text-neutral-600 text-xs">×</span>
                                        <span className="font-bold text-sm text-amber-300">{w.ingredientB}</span>
                                        <span className="ml-auto text-red-400 font-black text-xs">-{w.penaltyPoints} pts</span>
                                    </div>
                                    <p className="text-neutral-400 text-xs leading-relaxed">{w.explanation}</p>
                                </div>
                            </div>
                        ))}
                    </div>
                </div>
            )}

            {/* ════ AI INSIGHTS ════ */}
            {report.llmInsights?.length > 0 && (
                <div className="glass-card p-6 animate-fade-in-up" style={{ animationDelay: '350ms' }}>
                    <h3 className="text-sm font-black text-neutral-200 flex items-center gap-2 mb-5"><Brain className="w-4 h-4 text-cyan-400" /> AI Safety Insights</h3>
                    <div className="space-y-2.5">
                        {report.llmInsights.map((insight, i) => (
                            <div key={i} className="bg-cyan-500/[0.03] border border-cyan-500/10 rounded-xl px-4 py-3 text-neutral-400 text-xs leading-relaxed">{insight}</div>
                        ))}
                    </div>
                </div>
            )}

            {/* ════ STAT MODAL ════ */}
            {statModal && (
                <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/70 backdrop-blur-sm px-4" onClick={() => setStatModal(null)}>
                    <div className="relative bg-[#111] border border-white/10 rounded-2xl p-8 max-w-md w-full shadow-2xl animate-fade-in-up" onClick={e => e.stopPropagation()}>
                        <button onClick={() => setStatModal(null)} className="absolute top-4 right-4 text-neutral-500 hover:text-white transition-colors cursor-pointer"><X className="w-5 h-5" /></button>
                        <div className="w-12 h-12 rounded-xl flex items-center justify-center mb-4" style={{ background: `${STAT_MODAL_INFO[statModal].color}18`, border: `1px solid ${STAT_MODAL_INFO[statModal].color}30` }}>
                            <Shield className="w-6 h-6" style={{ color: STAT_MODAL_INFO[statModal].color }} />
                        </div>
                        <h2 className="text-lg font-black text-white mb-1">{STAT_MODAL_INFO[statModal].title}</h2>
                        <div className="text-4xl font-black mb-4" style={{ color: STAT_MODAL_INFO[statModal].color }}>
                            {statModal === 'Total' && report.totalIngredients}
                            {statModal === 'Flagged' && report.flaggedIngredients}
                            {statModal === 'Exceeded' && report.exceededCount}
                            {statModal === 'Violations' && report.combinationViolations}
                            <span className="text-sm text-neutral-500 font-normal ml-2">in this report</span>
                        </div>
                        <p className="text-neutral-400 text-sm leading-relaxed">{STAT_MODAL_INFO[statModal].body}</p>
                        <button onClick={() => setStatModal(null)} className="mt-6 w-full py-2.5 rounded-xl text-sm font-bold text-white transition-all cursor-pointer" style={{ background: `${STAT_MODAL_INFO[statModal].color}22`, border: `1px solid ${STAT_MODAL_INFO[statModal].color}44` }}>Got it</button>
                    </div>
                </div>
            )}
        </div>
    );
}

/* StatCard */
function StatCard({ icon, label, value, color, onClick }) {
    return (
        <div onClick={onClick} role="button" title={`Click to learn what "${label}" means`}
            className="group relative overflow-hidden flex flex-col items-center justify-center py-4 px-5 rounded-xl min-w-[100px] cursor-pointer border backdrop-blur-md transition-all hover:scale-105 active:scale-95 select-none"
            style={{ background: `${color}08`, borderColor: `${color}25` }}>
            <style>{SHIMMER_CSS}</style>
            <div className="absolute inset-0 bg-gradient-to-r from-transparent via-white/[0.03] to-transparent -translate-x-full group-hover:animate-[shimmer_2s_infinite]" />
            <div style={{ color }} className="mb-1.5 group-hover:animate-[heartbeat_1s_ease-in-out_infinite]">{icon}</div>
            <span className="text-xl font-black" style={{ color }}>{value}</span>
            <span className="text-neutral-500 text-[10px] font-bold uppercase tracking-widest mt-0.5">{label}</span>
        </div>
    );
}
