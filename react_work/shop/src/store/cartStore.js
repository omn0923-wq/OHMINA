// zustand: 중앙에서 자료를 관리하기 위한 라이브러리
import { create } from "zustand";
// 저장된 스테이트를 클래스 접근자 비슷하게 사용하기 위해 필요한 라이브러리
import { immer } from "zustand/middleware/immer";

const cartStore = create(
  immer((set) => ({
    cartData: [
      { id: 0, title: "White and Black", count: 2 },
      { id: 1, title: "Red Knit", count: 1 },
    ],
    // count를 + 하는 함수
    plusCount: (id) =>
      set((state) => {
        state.cartData[id].count++;
      }),
    // count를 - 하는 함수
    minusCount: (id) =>
      set((state) => {
        if (state.cartData[id].count > 0) {
          state.cartData[id].count--;
        }
      }),
    // 아이템을 추가하는 함수
    addItem: (item) =>
      // state: zustand가 관리하는 공통 데이터 영역
      set((state) => {
        state.cartData.push(item);
      }),
    // 삭제 처리 함수
    removeItem: (id) =>
      set((state) => {
        // 넘어온 id 값과 실제 cartData의 id와 비교해서 삭제 처리
        const idx = state.cartData.findIndex((x) => x.id === id);
        if (idx !== -1) state.cartData.splice(idx, 1);
      }),
  })),
);

export default cartStore;
