package semester1.practice12;


import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

public class Task15 {

    public static void run(){
        Comparator<ServerNode> cpuComparator = (a, b) -> {
            int result = Double.compare(b.getCpuLoad(), a.getCpuLoad());
            if (result == 0) {
                return a.getHostName().compareTo(b.getHostName());
            }
            return result;
        };
        TreeSet<ServerNode> cpuRanking = new TreeSet<>(cpuComparator);
        TreeSet<ServerNode> pingRanking = new TreeSet<>();
        ServerNode s1 = new ServerNode("Google", 20, 45.5);
        ServerNode s2 = new ServerNode("Amazon", 15, 80.2);
        ServerNode s3 = new ServerNode("Microsoft", 20, 60.0);
        ServerNode s4 = new ServerNode("Cloudflare", 10, 30.5);
        pingRanking.addAll(List.of(s1, s2, s3, s4));
        cpuRanking.addAll(List.of(s1, s2, s3, s4));
        System.out.println("Рейтинг за пінг:");
        pingRanking.forEach(System.out::println);
        System.out.println("\nРейтинг за CPU:");
        cpuRanking.forEach(System.out::println);

    }
}
class ServerNode implements Comparable<ServerNode>{
    private final String hostName;
    private final int pingMs;
    private final double cpuLoad;
    ServerNode(String hostName, int pingMs, double cpuLoad){
        this.hostName = hostName;
        this.pingMs = pingMs;
        this.cpuLoad = cpuLoad;
    }
    public String getHostName() {
        return hostName;
    }

    public int getPingMs() {
        return pingMs;
    }

    public double getCpuLoad() {
        return cpuLoad;
    }

    @Override
    public int compareTo(ServerNode o) {
        int result = Integer.compare(this.pingMs, o.pingMs);

        if (result == 0) {
            return this.hostName.compareTo(o.hostName);
        }

        return result;
    }
    @Override
    public String toString() {
        return hostName + " | Ping: " + pingMs + " ms | CPU: " + cpuLoad + "%";
    }

}
