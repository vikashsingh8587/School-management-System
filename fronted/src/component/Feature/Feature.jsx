import { useState } from "react";

function Feature({title}) {
    const [active,setActive]=useState(false);
   return(
    <>
    <div
    onClick={()=>setActive(!active)}
    className={`cursor-pointer p-4 text-shadow-amber-500 rounded-xl transition-all duration-300
    ${active?"bg-blue-500 text-white ":"bg-amber-400 text-black"}
   hover:bg-blue-400 hover:text-shadow-amber-50
    `
    }>
        {title}

    </div>
    </>
   ); 
}
export default Feature;