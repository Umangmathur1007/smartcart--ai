
interface Props{
    state:string;
}

export default function ShopperCard({state}:Props){

    const getColor=()=>{

        switch(state){

            case "Browser":
                return "#3b82f6";

            case "Comparer":
                return "#8b5cf6";

            case "Discount Seeker":
                return "#f59e0b";

            case "Cart Abandoner":
                return "#ef4444";

            case "Loyal Customer":
                return "#10b981";

            default:
                return "#6b7280";
        }

    }

    return(

        <div className="card">

            <div className="section-title">
                Current Shopper State
            </div>

            <div
                style={{
                    background:getColor(),
                    color:"white",
                    display:"inline-block",
                    padding:"15px 30px",
                    borderRadius:"30px",
                    fontSize:"30px",
                    fontWeight:"bold"
                }}
            >

                {state}

            </div>

        </div>

    );

}