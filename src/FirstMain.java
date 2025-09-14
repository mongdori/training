import java.util.Scanner;

public class FirstMain {

    /**
     * FirstMain의 속성 (멤버 변수). 얘는 왜 static 레벨에 있는 main 메서드 안에서 바로 scanner를 호출해서 쓰지 못하는가?
     * main 메서드가 FirstMain 안에 있으면 FirstMain에 속한 main 메서드이기에 FIrstMain의 속성을 사용할 수 있어야 하는거 아닌가?
     *
     * A : scanner와 main()의 존재 방식이 다르기 때문.
     * 인스턴스 멤버는 인스턴스를 생성해야 메모리에 존재. static은 클래스 로딩 시점에 먼저 올라감. 즉 클래스 로더가 클래스를 적재하는 순간 메서드 영역에 올라간다.
     * 하지만 이 시점에는 FirstMain 객체가 없기에 scanner라는 인스턴스 멤버도 존재하지 않는다.
     *
     * 클래스 로더가 클래스를 적재 -> 우리가 클래스를 실행하면 클래스 로더가 해당 클래스 정의를 읽어서 메모리에 올린다.
     * 즉, 설계도를 공용 저장소에 올린다. 하지만 실제 물건이 만들어진게 아니기 때문에 인스턴스 변수도 아직 생성하기 전이기에 접근하지 못한다.
     * static으로 선언한 변수나 메서드는 클래스 적재 순간에 같이 올라가는데
     * 그 이유는 객체를 생성하지 않고도 해당 클래스 내에서 공용 자원으로 사용되는 것들이 있을 수 있기에
     * 객체 생성하지 않고도 사용하기 위해 static으로 선언하여 클래스 적재 순간에 함께 메모리에 올리는 방식을 사용한다.
     */
    Scanner scanner = new Scanner(System.in);
    /**
     * static 메서드는 클래스 로더 (클래스 레벨) 에 생성된다. static 메서드는 왜 FirstMain의 속성을 바로 가지고 올 수 없는걸까? 왜 객체를 바로 생성해야 하지?
     * static 메서드는 static 레벨 즉, 클래스 로더에 있는 static 변수들을 바로 사용할 수 있다.
     * static 메서드에서 일반적인 인스턴스의 속성인 멤버 변수를 바로 사용하지 못한다. 당연하듯이 해당 인스턴스를 생성해야 안에 있는 속성을 사용할 수 있다.
     * 즉, static 레벨에 있는 main 메서드 안에서는 아직 FirstMain의 객체가 생성되지 않았기 때문에 FirstMain의 멤버 변수에 접근할 수 없다.
     */
    public static void main(String[] args) { // 이 main 메서드는 static 레벨이기에 클래스가 메모리에 로드될 때 같이 메모리에 올라감. 즉 해당 클래스를 생성과 무관하게 사용 가능
        Scanner in = new Scanner(System.in);
        System.out.print("첫 번째 숫자를 입력하세요: ");
        int first = in.nextInt(); // 이 변수는 메모리에 생성될 때 main 메서드라는 메모리(그런게 존재하나?)에 지역변수로 생성되고, 메서드가 종료되면 지역 변수도 메모리에서 삭제되는건가?
        // 지역 변수는 Stack에 저장된다. 메서드 호출이 끝나면 stack 프레임이 사라지면서 지역 변수도 같이 사라지게 된다.
        // 그에 반해 인스턴스 변수(멤버 변수)는 Heap에 저장되고, 객체가 new로 만들어져 있는 동안 살아있다.
        // 그럼 stack이 뭔지? 메모리 구조인건가?
        System.out.print("두 번째 숫자를 입력하세요: ");
        int second = in.nextInt();

        int sum = first + second;
        System.out.println("덧셈 결과: " + sum);

        int minus = first - second;
        System.out.println("뺄셈 결과: " + minus);
    }

}
