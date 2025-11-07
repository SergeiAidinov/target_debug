package target_debug;

import java.time.LocalDateTime;

public class TargetImpl implements Target {

	@Override
	public void work() {
		System.out.println(this.getClass() + " started");
		for (int i = 0; i < 50_000; i++) {
			System.out.println(i + " " + LocalDateTime.now() + " from " + this.getClass());
			try {
				Thread.currentThread().sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}

}
