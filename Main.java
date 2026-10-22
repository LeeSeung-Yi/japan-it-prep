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

        //조건문 if
        int studyHours1 = 3;
        System.out.println(studyHours1 >= 3);

        if (studyHours1  >= 3) {
            System.out.println("정답입니다.");
        }

        System.out.println(studyHours1 < 3);
        if (studyHours <= 1) {
            System.out.println("틀렸습니다.");
        }

        //if else
        int studyHours2 = 4;
        if (studyHours2 >= 3) {
            System.out.println("목표 달성!");
        } else{//else 뒤에는 조건을 쓰지 않음. 그게 아니면 다 포함. 출력문만 쓴다.
                    System.out.println("분발하세요");
                }
            }
        

}