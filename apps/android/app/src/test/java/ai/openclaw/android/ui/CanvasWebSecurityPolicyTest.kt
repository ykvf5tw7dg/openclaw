package ai.openclaw.android.ui

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CanvasWebSecurityPolicyTest {
  @Test
  fun allowsScaffoldAndHttpsNavigationInRelease() {
    assertTrue(
      CanvasWebSecurityPolicy.isAllowedNavigation(
        "file:///android_asset/CanvasScaffold/scaffold.html",
        isDebuggable = false,
      ),
    )
    assertTrue(
      CanvasWebSecurityPolicy.isAllowedNavigation(
        "https://example.com/app",
        isDebuggable = false,
      ),
    )
  }

  @Test
  fun blocksHttpNavigationInRelease() {
    assertFalse(
      CanvasWebSecurityPolicy.isAllowedNavigation(
        "http://openclaw.local:18789/__openclaw__/canvas/",
        isDebuggable = false,
      ),
    )
  }

  @Test
  fun allowsTrustedHttpNavigationInDebugOnly() {
    assertTrue(
      CanvasWebSecurityPolicy.isAllowedNavigation(
        "http://openclaw.local:18789/__openclaw__/canvas/",
        isDebuggable = true,
      ),
    )
    assertTrue(
      CanvasWebSecurityPolicy.isAllowedNavigation(
        "http://192.168.1.8:18789/",
        isDebuggable = true,
      ),
    )
    assertFalse(
      CanvasWebSecurityPolicy.isAllowedNavigation(
        "http://evil.example.com/",
        isDebuggable = true,
      ),
    )
  }

  @Test
  fun bridgeOriginMustBeTrusted() {
    assertTrue(
      CanvasWebSecurityPolicy.isTrustedBridgeOrigin(
        "file:///android_asset/CanvasScaffold/scaffold.html",
        isDebuggable = false,
      ),
    )
    assertTrue(
      CanvasWebSecurityPolicy.isTrustedBridgeOrigin(
        "https://example.com/page",
        isDebuggable = false,
      ),
    )
    assertFalse(
      CanvasWebSecurityPolicy.isTrustedBridgeOrigin(
        "http://openclaw.local:18789/",
        isDebuggable = false,
      ),
    )
    assertTrue(
      CanvasWebSecurityPolicy.isTrustedBridgeOrigin(
        "http://openclaw.local:18789/",
        isDebuggable = true,
      ),
    )
  }
}
