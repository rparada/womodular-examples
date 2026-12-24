package ehcm.webapps.fluffy.utils;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.config.AppenderRef;
import org.apache.logging.log4j.core.config.Configuration;
import org.apache.logging.log4j.core.config.ConfigurationSource;
import org.apache.logging.log4j.core.config.LoggerConfig;
import org.apache.logging.log4j.util.PropertiesUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LogUtils {
	private static final Logger log = LoggerFactory.getLogger(LogUtils.class);

	private LogUtils() {
	}

	public static void logLog4j2VersionAndLevels() {
		log.info("Log4j version {}", PropertiesUtil.class.getPackage().getImplementationVersion());
		LoggerContext context = (LoggerContext) LogManager.getContext(false);
		Configuration configuration = context.getConfiguration();
		log.info("Configuration loaded from {}", configurationLocation(configuration));
		logLoggerLevels(configuration);
	}

	private static String configurationLocation(Configuration configuration) {
		ConfigurationSource source = configuration.getConfigurationSource();
		if (source == null || source.getLocation() == null) {
			return "(none)";
		}
		return source.getLocation();
	}

	private static void logLoggerLevels(Configuration configuration) {
		log.info("Logger levels:");
		Map<String, LoggerConfig> loggers = configuration.getLoggers();
		TreeSet<String> names = new TreeSet<>(loggers.keySet());
		for (String name : names) {
			LoggerConfig loggerConfig = loggers.get(name);
			String label = name.isEmpty() ? "Root" : name;
			String level = loggerConfig.getLevel() == null ? "(inherited)" : loggerConfig.getLevel().toString();
			String additivity = Boolean.toString(loggerConfig.isAdditive());
			StringBuilder appenders = new StringBuilder();
			for (AppenderRef ref : loggerConfig.getAppenderRefs()) {
				if (appenders.length() > 0) {
					appenders.append(", ");
				}
				appenders.append(ref.getRef());
			}
			log.info("{}: {}; additivity={}; appenders={}", label, level, additivity, appenders);
		}
	}
}