package ai.openclaw.android.config

data class SystemConfigAccessState(
  val locked: Boolean = true,
  val unlockError: String? = null,
  val unlockedAtMs: Long? = null,
)
