import { create } from "zustand";

const userStore = create((set) => ({
  // state를 정의
  userName: "장원영",
  productName: ["나이키", "프로스펙스", "아디다스"],
  productStock: [10, 11, 12],
}));

export default userStore;
