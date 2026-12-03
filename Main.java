public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, Japan IT!");
    
        String name = "Seungyi";
        int age = 27;
        int nextAge = age + 1;

        System.out.println("이름: " + name);
        System.out.println("나이: " + age);
        System.out.println("내년 나이: " + nextAge);

        //연산
        int studyHours = 2;
        int nextstudyHours = studyHours + 1;
        System.out.println("오늘 공부한 시간:" + studyHours);
        System.out.println("내일 공부한 시간:" + nextstudyHours);

        //12.2 조건문 연습
        //  1) if와 else 참과 거짓일떄
        if (age < 20) {
            System.out.println("미자입니다.");//if: 참일때 실행
        } else {
            System.out.println("성인입니다."); //else: 거짓이면 실행
        }
        //  2)else if 조건이 참과 거짓 아닌, 여러 조건일 때
        //     ex.시험점수에 따라 등급을 나눌 때 
        int score = 85;

        if (score >= 90) {
            System.out.println("A등급입니다.");
        }
        //이제 여러 조건이 나오니까 else if를 쓴다.
        else if (score >= 80) {
            System.out.println("B등급입니다.");
        }
        else if (score >= 70) {
            System.out.println("C등급입니다.");
        }
        //마지막 조건 앞에는 아니라면이니까 else 사용
        //else 뒤에는 조건을 붙일 수 없음
        else {
            System.out.println("D등급입니다.");
        }

        //3) swith 문: 
        // if는 값이 이상이거나 이하일 때 숫자! 사용하기 좋고
        // switch 는 값이 딱 일치할 때 (여러개) 사용하기 좋음
        // -> 메뉴 번호가 1번인가? 1번이면 어떤 값 출력/요일이 월요일인가? 월요일이면 어떤 값 출력. 
        int menu = 2;
        switch (menu) {
            case 1:
                System.out.println("커피");
                break;//스위치문 종료 -> 다음 실행안되고 종료/ 없으면 일치하는 case 밑에 값 계속 실행하기 때문= **Fall-through(폴스루)**

            case 2:
                System.out.println("빵");
                break;

            case 3:
                System.out.println("아이스크림");
                break;
        
            default:
            System.out.println("없는 메뉴입니다.");
                break;
        }
        /*
        int day = 3;

switch (day) {
    case 1:
    case 2:
    case 3:
    case 4:
    case 5:
        System.out.println("평일입니다.");
        break;
    }
        */

    //12.3 반복문 공부
    //: 동일한 특정코드를 여러번 실행하는 문법 -> for, while

    //1. for문: 반벅 횟수가 정해져 있음 
    /*  for (처음값; 조건값; 증감식) {
            실행할 코드; -> 여기서는 i
        }
    */
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

    //while문 
    /*  
        초기식;
        while (조건식) {
        반복할 코드;
    }
     */
        int i = 1;
        while (i <= 5) {
            System.out.println(i);
            i++;//초기식, 조건식, 증감식을 와일문 바깥에 작성
        }

    }


}