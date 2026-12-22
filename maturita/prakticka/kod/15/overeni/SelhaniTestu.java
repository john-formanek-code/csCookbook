import static org.junit.platform.engine.discovery.DiscoverySelectors.selectClass;
import org.junit.platform.launcher.*;
import org.junit.platform.launcher.core.*;
import org.junit.platform.launcher.listeners.*;

public class SelhaniTestu {
    public static void main(String[] args) {
        SummaryGeneratingListener l = new SummaryGeneratingListener();
        LauncherFactory.create().execute(LauncherDiscoveryRequestBuilder.request()
            .selectors(selectClass(PrvocisloTestNajdeChybu.class)).build(), l);
        TestExecutionSummary s = l.getSummary();
        System.out.println("testů " + s.getTestsFoundCount() + ", prošlo " + s.getTestsSucceededCount()
            + ", selhalo " + s.getTestsFailedCount());
        for (TestExecutionSummary.Failure f : s.getFailures()) {
            System.out.println(f.getTestIdentifier().getDisplayName() + ": " + f.getException());
        }
        for (int n : new int[] { 4, 9, 25, 49, 15 }) {
            System.out.println(n + " -> " + PrvocisloSChybou.jePrvocislo(n));
        }
    }
}
