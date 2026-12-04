package mc.jonomore.flightParticles;

import java.nio.file.Path;
import net.ploomsy.selfdocs.PermissionDeclarations;
import org.junit.jupiter.api.Test;

/** Every permission the code checks (hasPermission and @Permission) is declared in plugin.yml. */
class PermissionsDeclaredTest {

  @Test
  void everyCheckedPermissionIsDeclared() {
    PermissionDeclarations.assertDeclared(Path.of("src/main/resources/plugin.yml"), Path.of("src/main/java"));
  }
}
