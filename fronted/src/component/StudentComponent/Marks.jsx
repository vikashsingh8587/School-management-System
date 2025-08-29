import BigCard from "../Feature/BigCard";
function Marks() {
    return (
        <div className="bg-gray-50 min-h-screen flex w-full p-10  justify-center ">
            <div className="w-full  bg-white rounded-xl border border-gray-200 shadow-sm overflow-hidden">

                <div className="flex-1 flex-col justify-between rounded-lg border bg-card text-card-foreground shadow-sm gap-4 p-6">
                   <div className="pb-5" >
                    <h1 className="text-sm font-medium">Academic Performance</h1>
                    <p>Your grades and marks across all subjects</p>
                   </div>
                   <hr className="my-3" />
                    <div>
                        <h1 className="text-sm font-medium">Current Semester - Spring 2024</h1>
                        <div className="border border-gray-500  rounded-lg bg-card my-4 px-3 " >
                            <BigCard title={"Data Structure"} describe={"assingment"} Remarks={"A+"} />
                        </div>
                         <div className="border border-gray-500  rounded-lg bg-card my-4  px-3 " >
                            <BigCard title={"Data Structure"} describe={"assingment"} Remarks={"A+"} />
                        </div>
                        <div className="border border-gray-500  rounded-lg bg-card my-4  px-3" >
                            <BigCard title={"Data Structure"} describe={"assingment"} Remarks={"A+"} />
                        </div>
                    </div>

                </div>

            </div>


        </div>
    )
}

export default Marks;