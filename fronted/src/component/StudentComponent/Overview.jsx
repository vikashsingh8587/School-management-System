
import BigCard from "../Feature/BigCard";
import Card from "../Feature/Card"
import {
  FaGraduationCap,
  FaBookOpen,
  FaDollarSign,
  FaCalendarCheck,
} from "react-icons/fa";

function Overview() {
  return (
    <div className="flex flex-col justify-between gap-y-10">
      <div className="grid gap-6 md:grid-cols-2 lg:grid-cols-4">
        <Card
          title="GPA"
          value="3.85"
          description="+0.15 from last semester"
          icon={<FaGraduationCap className="h-4 w-4 text-muted-foreground" />}
        />

        <Card
          title="Credits Completed"
          value="89"
          description="of 120 required"
          icon={<FaBookOpen className="h-4 w-4 text-muted-foreground" />}
        />

        <Card
          title="Outstanding Fees"
          value="$2,450"
          description="Due March 15"
          icon={<FaDollarSign className="h-4 w-4 text-muted-foreground" />}
        />

        <Card
          title="Attendance"
          value="92%"
          description="Above average"
          icon={<FaCalendarCheck className="h-4 w-4 text-muted-foreground" />}
        />
      </div>
      <div className="flex gap-6  px-6">
        <div className="flex-1 flex-col justify-between rounded-lg border bg-card text-card-foreground shadow-sm p-6">
          <div>
            <h1 className="text-sm font-medium">Recent Grade</h1>
            <BigCard title={"Data Structure"} describe={"assingment"} Remarks={"A+"} />
            <BigCard title={"Data Structure"} describe={"assingment"} Remarks={"A+"} />
            <BigCard title={"Data Structure"} describe={"assingment"} Remarks={"A+"} />
          </div>

        </div>
        <div className="flex-1 flex-col justify-space rounded-lg border bg-card text-card-foreground shadow-sm p-6">
          <div>
            <h1 className="text-sm font-medium">Recent Grade</h1>
            <BigCard title={"Data Structure"} describe={"assingment"} Remarks={"A+"} />
            <BigCard title={"Data Structure"} describe={"assingment"} Remarks={"A+"} />
            <BigCard title={"Data Structure"} describe={"assingment"} Remarks={"A+"} />
          </div>

        </div>
      </div>
    </div>
  );
}
export default Overview;