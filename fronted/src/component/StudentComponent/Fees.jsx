import FeeSummary from "../FeesFeature/FeeSummary"
import PaymentDueAlert from "../FeesFeature/PaymentDueAlert";
import PaymentHistory from "../FeesFeature/PaymentHistory";
function Fees() {
    return(
       <div className="bg-gray-100 min-h-screen p-4 sm:p-6 lg:p-8">
      <div className="max-w-7xl mx-auto grid grid-cols-1 lg:grid-cols-2 gap-8">
        
      
        <div>
          <FeeSummary />
        </div>
        
     
        <div className="space-y-8">
          <PaymentHistory />
          <PaymentDueAlert />
        </div>

      </div>
    </div>
    )
}

export default Fees;