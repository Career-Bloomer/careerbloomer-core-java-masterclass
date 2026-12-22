import java.lang.management.ManagementFactory;

public class GcPractice {
    public static void main(String[] args) throws Exception {
        var collectors = ManagementFactory.getGarbageCollectorMXBeans();
        System.out.println(!collectors.isEmpty());
        System.out.println(collectors.stream().allMatch(bean -> bean.getName() != null));
    }
}
