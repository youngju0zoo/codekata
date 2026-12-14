package two;

public class Six {
	class Solution {
		public int[] solution(int[] arr) {

			// 1. 배열의 길이가 1이면 [-1] 반환
			if (arr.length == 1) {
				return new int[]{-1};
			}

			// 2. 가장 작은 수 찾기
			int min = arr[0];

			for (int num : arr) {
				if (num < min) {
					min = num;
				}
			}

			// 3. 기존 배열보다 길이가 1 작은 배열 생성
			int[] answer = new int[arr.length - 1];

			// 4. 최솟값을 제외한 숫자 저장
			int index = 0;

			for (int num : arr) {
				if (num != min) {
					answer[index] = num;
					index++;
				}
			}

			// 5. 결과 반환
			return answer;
		}
	}
}
