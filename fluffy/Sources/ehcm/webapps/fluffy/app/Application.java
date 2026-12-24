package ehcm.webapps.fluffy.app;

import com.webobjects.foundation.NSLog;
import ehcm.webapps.fluffy.utils.LogUtils;
import er.extensions.appserver.ERXApplication;

public class Application extends ERXApplication {
	public static void main(String[] argv) {
		LogUtils.logLog4j2VersionAndLevels();
		ERXApplication.main(argv, Application.class);
	}

	public Application() {
		super();
		NSLog.out.appendln("Welcome to " + name() + " !");
		/* ** put your initialization code in here ** */
	}
}
