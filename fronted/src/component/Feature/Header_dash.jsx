import { FaBell } from "react-icons/fa";



function Header_dash({ title, name }) {
    return (
        <div className=" mb-8 ">
            <div className="flex items-center justify-between">
                <div >
                    <h1 className=" text-3xl font-bold text-gray-900">{title}</h1>
                    <p className=" mt-1 text-md text-gray-500">Welcome back,{name}</p>
                </div>
                <div className="space-x-4 items-center flex gap-4 ">
                    <FaBell className="text-xl text-gray-800" />
                    <img
                        src="https://images.pexels.com/photos/236047/pexels-photo-236047.jpeg?cs=srgb&dl=clouds-cloudy-countryside-236047.jpg&fm=jpg"   // public folder ke andar image rakho
                        alt="Profile"
                        className="w-12 h-12 rounded-full"
                    />

                </div>
            </div>



        </div>
    );
}
export default Header_dash;