function BigCard({title,describe,Remarks}) {
    return (
        
            <div className="flex flex-row items-center justify-between space-y-0 pb-2">
                <div >
                    <h1 className="text-lg text-bold ">{title}</h1>
                    <h3 className="text-sm text-gray-500 ">{describe}</h3>
                </div>
                <div className="bg-black text-shadow-white  text-white w-auto h-auto p-1">
                    {Remarks}

                </div>
            </div>

       
    );
}
export default BigCard;