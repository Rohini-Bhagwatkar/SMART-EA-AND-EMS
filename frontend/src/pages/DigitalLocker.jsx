import { Upload, FileText, Download } from 'lucide-react';

const DigitalLocker = () => {
    const documents = [
        { name: "Aadhaar Card.pdf", type: "Identity", size: "2.4 MB", date: "2025-01-10" },
        { name: "PAN Card.jpg", type: "Identity", size: "1.2 MB", date: "2025-01-12" },
        { name: "HDFC Statement.pdf", type: "Banking", size: "5.1 MB", date: "2025-01-20" },
    ];

    return (
        <div className="space-y-6">
            <div className="flex justify-between items-center">
                <h2 className="text-2xl font-bold text-gray-900">Digital Locker</h2>
                <button className="flex items-center px-4 py-2 bg-primary-600 text-white rounded-md hover:bg-primary-700">
                    <Upload className="h-5 w-5 mr-2" /> Upload Document
                </button>
            </div>

            <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6">
                {documents.map((doc, idx) => (
                    <div key={idx} className="card flex flex-col items-center text-center p-6">
                        <div className="h-16 w-16 bg-gray-100 rounded-full flex items-center justify-center mb-4">
                            <FileText className="h-8 w-8 text-primary-600" />
                        </div>
                        <h3 className="text-lg font-medium text-gray-900 truncate w-full">{doc.name}</h3>
                        <span className="text-sm text-gray-500 mb-1">{doc.type}</span>
                        <span className="text-xs text-gray-400 mb-4">{doc.date} • {doc.size}</span>

                        <div className="flex space-x-2 w-full">
                            <button className="flex-1 flex justify-center items-center px-3 py-2 border border-gray-300 rounded-md text-sm font-medium text-gray-700 bg-white hover:bg-gray-50">
                                View
                            </button>
                            <button className="flex-1 flex justify-center items-center px-3 py-2 border border-transparent rounded-md text-sm font-medium text-white bg-primary-600 hover:bg-primary-700">
                                <Download className="h-4 w-4 mr-1" /> Download
                            </button>
                        </div>
                    </div>
                ))}
            </div>
        </div>
    );
};

export default DigitalLocker;
