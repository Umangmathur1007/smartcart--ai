import "./RecommendationCard.css";

interface Props{
    recommendation:string;
}

export default function RecommendationCard({recommendation}:Props){

    return(

        <div className="card">

            <h2 className="section-title">
                🎯 Recommended Action
            </h2>

            <div className="recommendation-box">

                {recommendation}

            </div>

        </div>

    );

}