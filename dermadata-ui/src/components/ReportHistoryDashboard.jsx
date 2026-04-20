import { useState, useEffect } from 'react';
import { getReportHistory, deleteReport } from '../services/api';
import { 
    Clock, List, Trash2, ChevronRight, Search, 
    ArrowLeft, FlaskConical, ShieldCheck, AlertTriangle, AlertCircle,
    X, Download, ExternalLink, Camera, ImageOff
} from 'lucide-react';

const CATEGORIES = ['Shampoo', 'Soap', 'Conditioner'];

export default function ReportHistoryDashboard({ onBack, onViewReport, initialCategory = 'All' }) {
    const [history, setHistory] = useState([]);
    const [loading, setLoading] = useState(true);
    const [searchTerm, setSearchTerm] = useState('');
    const [screenshotModal, setScreenshotModal] = useState(null); // { item }
    const [activeCategory, setActiveCategory] = useState(initialCategory);

    useEffect(() => {
        loadHistory();
    }, []);

    useEffect(() => {
        setActiveCategory(initialCategory);
    }, [initialCategory]);

    const loadHistory = async () => {
        try {
            const data = await getReportHistory();
            setHistory(data);
        } catch (error) {
            console.error("Failed to load history", error);
        } finally {
            setLoading(false);
        }
    };

    const handleDelete = async (id, e) => {
        e.stopPropagation();
        if (window.confirm("Are you sure you want to delete this report?")) {
            try {
                await deleteReport(id);
                setHistory(history.filter(item => item.id !== id));
                if (screenshotModal?.id === id) setScreenshotModal(null);
            } catch (error) {
                alert("Failed to delete report");
            }
        }
    };

    const handleCardClick = (item) => {
        if (item.screenshotData) {
            setScreenshotModal(item);
        } else {
            // Legacy reports without screenshot — open interactive view directly
            onViewReport(JSON.parse(item.fullReportJson));
        }
    };

    const handleDownloadScreenshot = (item) => {
        const a = document.createElement('a');
        a.href = item.screenshotData;
        a.download = `dermadata-report-${item.productName || item.productType}-${item.safetyScore}.png`
            .toLowerCase().replace(/\s+/g, '-');
        a.click();
    };

    const filteredHistory = history.filter(item => 
        item.productName?.toLowerCase().includes(searchTerm.toLowerCase()) ||
        item.productType?.toLowerCase().includes(searchTerm.toLowerCase())
    );

    const getScoreColor = (category) => {
        switch(category) {
            case 'SAFE': return 'text-emerald-400 bg-emerald-500/10 border-emerald-500/20';
            case 'CAUTION': return 'text-amber-400 bg-amber-500/10 border-amber-500/20';
            case 'DANGER': return 'text-red-400 bg-red-500/10 border-red-500/20';
            default: return 'text-neutral-400 bg-white/5 border-white/10';
        }
    };

    const StatusIcon = ({ category }) => {
        switch(category) {
            case 'SAFE': return <ShieldCheck className="w-4 h-4 text-emerald-400" />;
            case 'CAUTION': return <AlertTriangle className="w-4 h-4 text-amber-400" />;
            case 'DANGER': return <AlertCircle className="w-4 h-4 text-red-400" />;
            default: return null;
        }
    };

    const ReportCard = ({ item }) => (
        <div 
            onClick={() => handleCardClick(item)}
            className="glass-card group hover:border-emerald-500/30 transition-all cursor-pointer relative overflow-hidden active:scale-[0.98]"
        >
            {/* Thumbnail strip */}
            {item.screenshotData ? (
                <div className="w-full h-28 overflow-hidden border-b border-white/5 relative">
                    <img 
                        src={item.screenshotData} 
                        alt="Report screenshot"
                        className="w-full h-full object-cover object-top group-hover:scale-105 transition-transform duration-500"
                    />
                    {/* Overlay on hover */}
                    <div className="absolute inset-0 bg-black/50 opacity-0 group-hover:opacity-100 transition-opacity flex items-center justify-center gap-2">
                        <div className="flex items-center gap-1.5 bg-black/80 border border-white/20 text-white text-[10px] font-bold px-3 py-1.5 rounded-full">
                            <Camera className="w-3 h-3" /> View Screenshot
                        </div>
                    </div>
                </div>
            ) : (
                <div className="w-full h-28 border-b border-white/5 flex flex-col items-center justify-center gap-1 bg-white/[0.02]">
                    <ImageOff className="w-6 h-6 text-neutral-700" />
                    <span className="text-[10px] text-neutral-700 font-medium">No screenshot</span>
                </div>
            )}

            <div className="p-5 space-y-4">
                <div className="flex justify-between items-start">
                    <div className="space-y-1">
                        <h3 className="font-bold text-neutral-200 line-clamp-1">{item.productName || 'Unnamed Product'}</h3>
                        <p className="text-[10px] text-neutral-500 font-mono">{new Date(item.analysisDate).toLocaleDateString()} · {new Date(item.analysisDate).toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })}</p>
                    </div>
                    <div className={`px-2 py-1 rounded-lg border text-[10px] font-black flex items-center gap-1.5 ${getScoreColor(item.scoreCategory)}`}>
                        <StatusIcon category={item.scoreCategory} />
                        {item.safetyScore}
                    </div>
                </div>

                <div className="flex items-center justify-between pt-2">
                    <div className="flex items-center gap-2">
                        <FlaskConical className="w-3.5 h-3.5 text-neutral-600" />
                        <span className="text-[10px] text-neutral-500 font-bold uppercase tracking-wider">Full Report</span>
                    </div>
                    <div className="flex items-center gap-2">
                        <button 
                            onClick={(e) => handleDelete(item.id, e)}
                            className="p-2 rounded-lg bg-red-500/0 hover:bg-red-500/10 text-neutral-600 hover:text-red-400 transition-all"
                            title="Delete History"
                        >
                            <Trash2 className="w-3.5 h-3.5" />
                        </button>
                        <div className="p-2 rounded-lg bg-white/5 group-hover:bg-emerald-500 text-neutral-400 group-hover:text-black transition-all">
                            <ChevronRight className="w-4 h-4" />
                        </div>
                    </div>
                </div>
            </div>
            {/* Accent line */}
            <div className={`absolute bottom-0 left-0 h-1 transition-all ${
                item.scoreCategory === 'SAFE' ? 'bg-emerald-500 w-full' : 
                item.scoreCategory === 'CAUTION' ? 'bg-amber-500 w-1/2' : 'bg-red-500 w-1/3'
            }`} />
        </div>
    );

    return (
        <div className="space-y-8 animate-fade-in">
            {/* Header */}
            <div className="flex items-center justify-between">
                <button onClick={onBack} className="flex items-center gap-2 text-neutral-400 hover:text-white transition-colors cursor-pointer text-sm font-bold group">
                    <ArrowLeft className="w-4 h-4 group-hover:-translate-x-1 transition-transform" /> BACK TO ANALYZER
                </button>
                <div className="flex items-center gap-3">
                    <div className="relative">
                        <Search className="w-4 h-4 text-neutral-600 absolute left-3 top-1/2 -translate-y-1/2" />
                        <input 
                            type="text" 
                            placeholder="Search history..." 
                            value={searchTerm}
                            onChange={(e) => setSearchTerm(e.target.value)}
                            className="bg-white/5 border border-white/10 rounded-xl pl-10 pr-4 py-2 text-xs text-neutral-200 focus:outline-none focus:border-emerald-500/30 transition-all w-64"
                        />
                    </div>
                </div>
            </div>

            <div className="space-y-4">
                <h1 className="text-3xl font-black text-neutral-100 flex items-center gap-3">
                    <Clock className="w-8 h-8 text-emerald-400" /> Analysis History
                </h1>
                <p className="text-neutral-500 text-sm">Your previous safety reports. Click any card to view its screenshot.</p>
            </div>

            {/* Category Filter Buttons */}
            <div className="flex flex-wrap gap-2 animate-fade-in-up" style={{ animationDelay: '100ms' }}>
                {['All', ...CATEGORIES].map(cat => (
                    <button
                        key={cat}
                        onClick={() => setActiveCategory(cat)}
                        className={`px-5 py-2 rounded-xl text-xs font-black transition-all cursor-pointer border
                            ${activeCategory === cat 
                                ? 'bg-emerald-500 border-emerald-500 text-black shadow-[0_0_15px_rgba(16,185,129,0.4)]' 
                                : 'bg-white/5 border-white/10 text-neutral-400 hover:bg-white/10'}`}
                    >
                        {cat.toUpperCase()} {cat !== 'All' && `(${history.filter(h => h.productType === cat).length})`}
                    </button>
                ))}
            </div>

            {loading ? (
                <div className="flex flex-col items-center justify-center py-20 space-y-4">
                    <div className="w-12 h-12 border-4 border-emerald-500/20 border-t-emerald-500 rounded-full animate-spin" />
                    <p className="text-neutral-500 text-sm animate-pulse">Loading history...</p>
                </div>
            ) : history.length === 0 ? (
                <div className="glass-card py-20 flex flex-col items-center justify-center text-center space-y-4">
                    <div className="p-4 rounded-full bg-white/5 border border-white/10">
                        <List className="w-10 h-10 text-neutral-600" />
                    </div>
                    <div className="space-y-1">
                        <p className="text-neutral-300 font-bold">No saved reports found</p>
                        <p className="text-neutral-500 text-sm">Analyze products and save them to see them here.</p>
                    </div>
                </div>
            ) : (
                <div className="space-y-12">
                    {activeCategory === 'All' ? (
                        /* Clubbed View for 'All' */
                        <div className="space-y-6">
                            <div className="flex items-center gap-3 border-b border-white/5 pb-2">
                                <span className="text-sm font-black text-neutral-400 uppercase tracking-[0.2em]">All Analysis Reports</span>
                                <span className="text-[10px] bg-emerald-500/10 text-emerald-400 px-2 py-0.5 rounded-full border border-emerald-500/20">{filteredHistory.length}</span>
                            </div>
                            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
                                {filteredHistory.sort((a, b) => new Date(b.analysisDate) - new Date(a.analysisDate)).map(item => (
                                    <ReportCard key={item.id} item={item} />
                                ))}
                            </div>
                        </div>
                    ) : (
                        /* Filtered View for specific category */
                        <div className="space-y-6">
                            <div className="flex items-center gap-3 border-b border-white/5 pb-2">
                                <span className="text-sm font-black text-neutral-400 uppercase tracking-[0.2em]">{activeCategory} Reports</span>
                                <span className="text-[10px] bg-emerald-500/10 text-emerald-400 px-2 py-0.5 rounded-full border border-emerald-500/20">
                                    {filteredHistory.filter(h => h.productType === activeCategory).length}
                                </span>
                            </div>
                            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
                                {filteredHistory
                                    .filter(h => h.productType === activeCategory)
                                    .sort((a, b) => new Date(b.analysisDate) - new Date(a.analysisDate))
                                    .map(item => <ReportCard key={item.id} item={item} />)
                                }
                                {filteredHistory.filter(h => h.productType === activeCategory).length === 0 && (
                                    <div className="col-span-full py-20 text-center glass-card border-dashed">
                                        <p className="text-neutral-500 text-sm italic">No {activeCategory.toLowerCase()} reports matching your search.</p>
                                    </div>
                                )}
                            </div>
                        </div>
                    )}
                </div>
            )}

            {/* ═══════════════ SCREENSHOT MODAL ═══════════════ */}
            {screenshotModal && (
                <div 
                    className="fixed inset-0 z-50 flex items-center justify-center bg-black/80 backdrop-blur-md px-4 py-6 animate-fade-in"
                    onClick={() => setScreenshotModal(null)}
                >
                    <div 
                        className="relative bg-[#0d0d0d] border border-white/10 rounded-2xl shadow-2xl w-full max-w-4xl flex flex-col max-h-[90vh]"
                        onClick={e => e.stopPropagation()}
                    >
                        {/* Modal header */}
                        <div className="flex items-center justify-between px-6 py-4 border-b border-white/10 flex-shrink-0">
                            <div className="space-y-0.5">
                                <h2 className="text-base font-black text-neutral-100 flex items-center gap-2">
                                    <Camera className="w-4 h-4 text-emerald-400" />
                                    {screenshotModal.productName || 'Report Screenshot'}
                                </h2>
                                <p className="text-[11px] text-neutral-500 font-mono">
                                    {screenshotModal.productType} · Score: <span className={`font-bold ${screenshotModal.scoreCategory === 'SAFE' ? 'text-emerald-400' : screenshotModal.scoreCategory === 'CAUTION' ? 'text-amber-400' : 'text-red-400'}`}>{screenshotModal.safetyScore}/100</span> · {new Date(screenshotModal.analysisDate).toLocaleString()}
                                </p>
                            </div>
                            <button 
                                onClick={() => setScreenshotModal(null)}
                                className="p-2 rounded-lg hover:bg-white/10 text-neutral-500 hover:text-white transition-all cursor-pointer"
                            >
                                <X className="w-5 h-5" />
                            </button>
                        </div>

                        {/* Screenshot image — scrollable */}
                        <div className="flex-1 overflow-y-auto p-4 custom-scrollbar">
                            <img 
                                src={screenshotModal.screenshotData}
                                alt="Full report screenshot"
                                className="w-full rounded-xl border border-white/5 shadow-xl"
                            />
                        </div>

                        {/* Modal footer — action buttons */}
                        <div className="flex items-center justify-end gap-3 px-6 py-4 border-t border-white/10 flex-shrink-0">
                            <button
                                onClick={() => handleDownloadScreenshot(screenshotModal)}
                                className="flex items-center gap-2 px-4 py-2 rounded-xl bg-white/5 border border-white/10 text-neutral-300 hover:bg-white/10 text-xs font-bold transition-all cursor-pointer"
                            >
                                <Download className="w-4 h-4" /> Download PNG
                            </button>
                            <button
                                onClick={() => {
                                    console.log("ReportHistoryDashboard: Opening interactive report from modal. JSON:", screenshotModal.fullReportJson);
                                    onViewReport(JSON.parse(screenshotModal.fullReportJson));
                                    setScreenshotModal(null);
                                }}
                                className="flex items-center gap-2 px-5 py-2 rounded-xl bg-emerald-500 hover:bg-emerald-400 text-black text-xs font-black transition-all cursor-pointer shadow-[0_0_20px_rgba(16,185,129,0.3)]"
                            >
                                <ExternalLink className="w-4 h-4" /> Open Interactive Report
                            </button>
                        </div>
                    </div>
                </div>
            )}
        </div>
    );
}
