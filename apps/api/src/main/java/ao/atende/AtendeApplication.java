package ao.atende;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import java.util.Arrays;
import java.util.Set;

@SpringBootApplication
public class AtendeApplication {

    public static void main(String[] args) {
        var application = new SpringApplication(AtendeApplication.class);
        application.addInitializers((ApplicationContextInitializer<ConfigurableApplicationContext>) context -> {
            var activeProfiles = context.getEnvironment().getActiveProfiles();
            if (activeProfiles.length == 0
                    || !Arrays.stream(activeProfiles).allMatch(Set.of("local", "test")::contains)) {
                throw new IllegalStateException("A fundação do ATENDE permite apenas os perfis local e test.");
            }
        });
        application.run(args);
    }
}
