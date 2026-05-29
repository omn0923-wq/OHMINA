import DetailInfo from "./DetailInfor";
import Shipping from "./Shipping";
import SizeGuide from "./SizeGuide";
import Review from "./Review";

function TabContent({ tabState, id, review, addReview }) {
  return [
    <DetailInfo id={id} />,
    <SizeGuide />,
    <Shipping />,
    <Review review={review} addReview={addReview} />,
  ][tabState];
}

export default TabContent;
