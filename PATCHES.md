# Patches

> Generated from `patches-list.json` for **[v1.13.0-dev.1](https://github.com/rimixyz/morphe-patches/releases/tag/v1.13.0-dev.1)** (`dev`)&nbsp;&nbsp;&middot;&nbsp;&nbsp;**60 patches** across **22 apps**&nbsp;&nbsp;&middot;&nbsp;&nbsp;back to [README](README.md)

---

## 17TRACK (yqtrack.app)

<img src="https://publicmetadata.co.uk/yqtrack.app" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=yqtrack.app)

**Supported versions:**

| 3.1.6896.1 |
| :---: |

| Patch | Details |
|---|---|
| <a id="17track-disable-ads-and-tracking"></a>[**Disable ads and tracking**](patches/src/main/kotlin/app/rimixyz/patches/seventrack/DisableAdsAndTrackingPatch.kt) | Blocks all AdMob and Flutter Google Mobile Ads formats, hides the 'Deals' tab and campaign promos, disables Firebase Analytics, Crashlytics, and Facebook SDK auto-tracking, and removes Advertising ID permissions. |
| <a id="17track-fix-firebase-after-re-signing"></a>[**Fix Firebase after re-signing**](patches/src/main/kotlin/app/rimixyz/patches/seventrack/FixFirebaseAfterResignPatch.kt) | Restores the original certificate SHA-1 so Firebase Auth (Google login) and push notifications keep working after the APK is re-signed. |

---

## Auto Clicker (com.truedevelopersstudio.automatictap.autoclicker)

<img src="https://publicmetadata.co.uk/com.truedevelopersstudio.automatictap.autoclicker" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=com.truedevelopersstudio.automatictap.autoclicker)

**Supported versions:**

| 2.3.0 |
| :---: |

| Patch | Details |
|---|---|
| <a id="auto-clicker-disable-ads-and-tracking"></a>[**Disable ads and tracking**](patches/src/main/kotlin/app/rimixyz/patches/autoclicker/DisableAdsAndTrackingPatch.kt) | Blocks ads, analytics, crash reporting, and advertising ID access. Auto Clicker requires Accessibility. |
| <a id="auto-clicker-unlock-pro"></a>[**Unlock Pro**](patches/src/main/kotlin/app/rimixyz/patches/autoclicker/UnlockProPatch.kt) | Unlocks local Pro features and removes ads. Enable Auto Clicker in Accessibility. On Android 17, use Allow restricted settings in the app info menu first if needed. |

---

## Auto Clicker (for Games) (autoclicker.clicker.autoclickerapp.autoclickerforgames)

<img src="https://publicmetadata.co.uk/autoclicker.clicker.autoclickerapp.autoclickerforgames" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=autoclicker.clicker.autoclickerapp.autoclickerforgames)

**Supported versions:**

| 1.4.9 |
| :---: |

| Patch | Details |
|---|---|
| <a id="auto-clicker-for-games-disable-integrity-check"></a>[**Disable integrity check**](patches/src/main/kotlin/app/rimixyz/patches/autoclickerforgames/DisableIntegrityCheckPatch.kt) | Prevents the splash-screen integrity dialog ("corrupted file") on patched builds. |
| <a id="auto-clicker-for-games-remove-ads"></a>[**Remove Ads**](patches/src/main/kotlin/app/rimixyz/patches/autoclickerforgames/RemoveAdsPatch.kt) | Grants the paid remove-ads entitlement the app reads locally (no purchase required). |

---

## CleanX (com.xstudios.cleanx)

<img src="https://publicmetadata.co.uk/com.xstudios.cleanx" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=com.xstudios.cleanx)

**Supported versions:**

| 1.0.10 |
| :---: |

| Patch | Details |
|---|---|
| <a id="cleanx-disable-pairip-license-check"></a>[**Disable PairIP license check**](patches/src/main/kotlin/app/rimixyz/patches/cleanx/DisablePairIpLicenseCheckPatch.kt) | Neutralizes the PairIP license check so the re-signed APK can start, without removing its components. |
| <a id="cleanx-hide-trial-banner"></a>[**Hide trial banner**](patches/src/main/kotlin/app/rimixyz/patches/cleanx/HideTrialBannerPatch.kt) | Hides the free-trial upsell pill on the home screen and the pro card in Settings. |
| <a id="cleanx-unlock-premium"></a>[**Unlock premium**](patches/src/main/kotlin/app/rimixyz/patches/cleanx/UnlockPremiumPatch.kt) | Grants the local premium state the app reads for its paywall and gated features (deleting photos, videos, apps, contacts and emails, swipe clean, video compression). |

---

## Daylio (net.daylio)

<img src="https://publicmetadata.co.uk/net.daylio" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=net.daylio)

**Supported versions:**

| 1.72.0 |
| :---: |

| Patch | Details |
|---|---|
| <a id="daylio-unlock-premium"></a>[**Unlock premium**](patches/src/main/kotlin/app/rimixyz/patches/daylio/UnlockPremiumPatch.kt) | Unlocks all premium features in Daylio by forcing the local premium state the app checks. |

---

## Easy Voice Recorder (com.coffeebeanventures.easyvoicerecorder)

<img src="https://publicmetadata.co.uk/com.coffeebeanventures.easyvoicerecorder" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=com.coffeebeanventures.easyvoicerecorder)

**Supported versions:**

| 3.1.0 |
| :---: |

| Patch | Details |
|---|---|
| <a id="easy-voice-recorder-unlock-pro"></a>[**Unlock Pro**](patches/src/main/kotlin/app/rimixyz/patches/easyvoicerecorder/UnlockProPatch.kt) | Unlocks all Pro features in Easy Voice Recorder by forcing the local Pro state the app checks. Note: downloading the transcription model does not work. |

---

## HabitNow (com.habitnow)

<img src="https://publicmetadata.co.uk/com.habitnow" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=com.habitnow)

**Supported versions:**

| 2.5.5 |
| :---: |

| Patch | Details |
|---|---|
| <a id="habitnow-bypass-pairip-protection"></a>[**Bypass PairIP protection**](patches/src/main/kotlin/app/rimixyz/patches/habitnow/BypassPairIpPatch.kt) | Restores the obfuscated runtime values and disables the PairIP virtual machine. |
| <a id="habitnow-disable-analytics-and-tracking"></a>[**Disable analytics and tracking**](patches/src/main/kotlin/app/rimixyz/patches/habitnow/DisableAnalyticsAndTrackingPatch.kt) | Disables Firebase Analytics and Crashlytics collection and removes advertising ID permissions. |
| <a id="habitnow-unlock-premium"></a>[**Unlock premium**](patches/src/main/kotlin/app/rimixyz/patches/habitnow/UnlockPremiumPatch.kt) | Grants the local premium state the app reads for its paid features. |

---

## Libra Weight Manager (net.cachapa.libra)

<img src="https://publicmetadata.co.uk/net.cachapa.libra" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=net.cachapa.libra)

**Supported versions:**

| 4.9.17 |
| :---: |

| Patch | Details |
|---|---|
| <a id="libra-weight-manager-unlock-pro"></a>[**Unlock Pro**](patches/src/main/kotlin/app/rimixyz/patches/libra/UnlockProPatch.kt) | Grants the Pro entitlement locally (including ad-free) by marking the RevenueCat entitlements as active. |

---

## Lollipop Screen Recorder (com.blogspot.byterevapps.lollipopscreenrecorder)

<img src="https://publicmetadata.co.uk/com.blogspot.byterevapps.lollipopscreenrecorder" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=com.blogspot.byterevapps.lollipopscreenrecorder)

**Supported versions:**

| 4.22.1 |
| :---: |

| Patch | Details |
|---|---|
| <a id="lollipop-screen-recorder-unlock-pro"></a>[**Unlock Pro**](patches/src/main/kotlin/app/rimixyz/patches/lollipopscreenrecorder/UnlockProPatch.kt) | Unlocks Pro features in Lollipop Screen Recorder by forcing the local paid state the app checks. |

---

## MyTherapy (eu.smartpatient.mytherapy)

<img src="https://publicmetadata.co.uk/eu.smartpatient.mytherapy" width="48" height="48" align="top" alt="">

**Status:** ⭐ Actively Maintained&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=eu.smartpatient.mytherapy)

**Supported versions:**

| 4.18.3 |
| :---: |

| Patch | Details |
|---|---|
| <a id="mytherapy-disable-all-ads"></a>[**Disable all ads**](patches/src/main/kotlin/app/rimixyz/patches/mytherapy/DisableAllAdsPatch.kt) | Blocks all ad formats (banner, native, interstitial and rewarded), stops Mobile Ads/mediation SDK initialization, and skips UMP ad consent prompts. |
| <a id="mytherapy-disable-analytics-and-tracking"></a>[**Disable analytics and tracking**](patches/src/main/kotlin/app/rimixyz/patches/mytherapy/DisableAnalyticsAndTrackingPatch.kt) | Disables Firebase Analytics, AppsFlyer attribution, Sentry diagnostics, internal analytics tracking, and removes Advertising ID permissions. |
| <a id="mytherapy-disable-pairip-license-check"></a>[**Disable PairIP license check**](patches/src/main/kotlin/app/rimixyz/patches/mytherapy/DisablePairIpLicenseCheckPatch.kt) | Neutralizes the PairIP license check so the re-signed APK can start, without removing its components. |
| <a id="mytherapy-local-backup-and-restore"></a>[**Local backup and restore**](patches/src/main/kotlin/app/rimixyz/patches/mytherapy/LocalBackupPatch.kt) | Adds a Local Backup & Restore item to Settings to export/restore local .zip backups (with automatic rollback) and import official MyTherapy Archive CSV history. |
| <a id="mytherapy-unlock-plus-benefits"></a>[**Unlock Plus benefits**](patches/src/main/kotlin/app/rimixyz/patches/mytherapy/UnlockPlusBenefitsPatch.kt) | Grants the local Plus state the app reads for ad-free access, extra calendar days and the PDF entry point. |

---

## New Star Soccer (com.newstargames.newstarsoccer)

<img src="https://publicmetadata.co.uk/com.newstargames.newstarsoccer" width="48" height="48" align="top" alt="">

**Status:** ⭐ Actively Maintained&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=com.newstargames.newstarsoccer)

**Supported versions:**

| 4.35 |
| :---: |

| Patch | Details |
|---|---|
| <a id="new-star-soccer-convert-iap-items-to-star-bux"></a>[**Convert IAP items to Star Bux**](patches/src/main/kotlin/app/rimixyz/patches/newstarsoccer/InGameEconomyPatch.kt) | Converts real-money boots, Super NRG drinks, and Pro/Expert agents and trainers into Star Bux purchases in both modern and classic UI, and replaces the dead Buy Bux redirect with an in-game insufficient-funds banner. |
| <a id="new-star-soccer-disable-ads"></a>[**Disable ads**](patches/src/main/kotlin/app/rimixyz/patches/newstarsoccer/DisableAdsPatch.kt) | Blocks AdMob and DT Exchange/Fyber interstitial ads, removes the built-in promo interstitial, and hides the promotional "Games we like" button while keeping opt-in rewarded videos. |
| <a id="new-star-soccer-disable-analytics-and-tracking"></a>[**Disable analytics and tracking**](patches/src/main/kotlin/app/rimixyz/patches/newstarsoccer/DisableAnalyticsAndTrackingPatch.kt) | Disables Firebase Analytics, Flurry analytics and startup measurement, and removes Advertising ID permissions. |
| <a id="new-star-soccer-disable-google-play-games"></a>[**Disable Google Play Games**](patches/src/main/kotlin/app/rimixyz/patches/newstarsoccer/DisableGooglePlayGamesPatch.kt) | Disables broken Google Play Games auto-sign-in on re-signed APKs and hides the dead Play Games button on the Career screen (modern and classic UI). |
| <a id="new-star-soccer-disable-remote-config-and-cloud-overrides"></a>[**Disable remote config and cloud overrides**](patches/src/main/kotlin/app/rimixyz/patches/newstarsoccer/DisableCloudOverridesPatch.kt) | Freezes the in-game Cloud/DLC/Cohort override system so remote updates and cached DLC files can never overwrite local patched assets or TweakValues, and speeds up startup. |
| <a id="new-star-soccer-disable-retention-notifications"></a>[**Disable retention notifications**](patches/src/main/kotlin/app/rimixyz/patches/newstarsoccer/DisableRetentionNotificationsPatch.kt) | Prevents the game from scheduling local "come back and play" reminder notifications whenever it goes to the background. |
| <a id="new-star-soccer-enhanced-replays-and-mp4gif-export"></a>[**Enhanced replays and MP4/GIF export**](patches/src/main/kotlin/app/rimixyz/patches/newstarsoccer/EnhancedReplaysPatch.kt) | Adds a Replay Studio button during goal replays to customize playback speed, loop, slow-mo overlays, all-chance replays, and export clean HUD-free MP4 videos or animated GIFs. |
| <a id="new-star-soccer-fix-text-input-backspace"></a>[**Fix text input backspace**](patches/src/main/kotlin/app/rimixyz/patches/newstarsoccer/FixTextInputBackspacePatch.kt) | Fixes backspace when typing names in the game by using the in-game keyboard, which has a working delete button. |
| <a id="new-star-soccer-retro-season-selector"></a>[**Retro season selector**](patches/src/main/kotlin/app/rimixyz/patches/newstarsoccer/RetroSeasonSelectorPatch.kt) | Prompts to choose a historical club database (2011–2026) bundled in the APK whenever you start a new career. Existing careers are unaffected. |
| <a id="new-star-soccer-save-backup-and-restore"></a>[**Save backup and restore**](patches/src/main/kotlin/app/rimixyz/patches/newstarsoccer/SaveBackupPatch.kt) | Adds a Backup button to the Career screen (modern and classic UI) to export and restore your full save via the system file picker, with automatic rollback protection. |
| <a id="new-star-soccer-unlock-pro-features"></a>[**Unlock Pro features**](patches/src/main/kotlin/app/rimixyz/patches/newstarsoccer/UnlockProPatch.kt) | Unlocks the Pro license, ad removal, pitches/weather and special balls by setting the local license flags the game checks. |

---

## Notisave (com.tenqube.notisave)

<img src="https://publicmetadata.co.uk/com.tenqube.notisave" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=com.tenqube.notisave)

**Supported versions:**

| 274.1.3.2 |
| :---: |

| Patch | Details |
|---|---|
| <a id="notisave-disable-ads-and-tracking"></a>[**Disable ads and tracking**](patches/src/main/kotlin/app/rimixyz/patches/notisave/DisableAdsAndTrackingPatch.kt) | Blocks ads, disables Blytics, Singular, Firebase Analytics and AppMetrica activation, and prevents Advertising ID lookups. |
| <a id="notisave-translate-to-brazilian-portuguese"></a>[**Translate to Brazilian Portuguese**](patches/src/main/kotlin/app/rimixyz/patches/notisave/TranslatePortuguesePatch.kt) | Adds Brazilian Portuguese translations for Notisave when the device language is Portuguese (Brazil). |
| <a id="notisave-unlock-premium"></a>[**Unlock premium**](patches/src/main/kotlin/app/rimixyz/patches/notisave/UnlockPremiumPatch.kt) | Grants the local premium state the app reads for its paywall, VIP support, settings locks and ad-free UI. |

---

## POCO Launcher (com.mi.android.globallauncher)

<img src="https://publicmetadata.co.uk/com.mi.android.globallauncher" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=com.mi.android.globallauncher)

**Supported versions:**

| RELEASE-7.50.06.2599-10091027 |
| :---: |

| Patch | Details |
|---|---|
| <a id="poco-launcher-enable-non-xiaomi-device-compatibility"></a>[**Enable non-Xiaomi device compatibility**](patches/src/main/kotlin/app/rimixyz/patches/pocolauncher/NonXiaomiCompatibilityPatch.kt) | Enables rootless POCO Launcher on non-Xiaomi Android 14+ devices with native widgets, badges, hidden apps, gestures, icon/label customization, double-tap to lock, and battery optimization. |

---

## Recover Deleted Messages (recover.deleted.messages.business.messagerecovery)

<img src="https://publicmetadata.co.uk/recover.deleted.messages.business.messagerecovery" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=recover.deleted.messages.business.messagerecovery)

**Supported versions:**

| 1.0.30 |
| :---: |

| Patch | Details |
|---|---|
| <a id="recover-deleted-messages-disable-pairip-license-check"></a>[**Disable PairIP license check**](patches/src/main/kotlin/app/rimixyz/patches/recoverdeletedmessages/DisablePairIpLicenseCheckPatch.kt) | Neutralizes the PairIP license check so the re-signed APK can start, without removing its components. |
| <a id="recover-deleted-messages-unlock-premium"></a>[**Unlock premium**](patches/src/main/kotlin/app/rimixyz/patches/recoverdeletedmessages/UnlockPremiumPatch.kt) | Grants the local premium state the app reads for the VIP paywall and the paid remove-ads entitlement. |

---

## Retro Bowl (com.newstargames.retrobowl)

<img src="https://publicmetadata.co.uk/com.newstargames.retrobowl" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=com.newstargames.retrobowl)

**Supported versions:**

| 1.6.54 |
| :---: |

| Patch | Details |
|---|---|
| <a id="retro-bowl-free-coaching-credits"></a>[**Free Coaching Credits**](patches/src/main/kotlin/app/rimixyz/patches/retrobowl/FreeCoachingCreditsPatch.kt) | Gives you the paid Coaching Credit packs for free. |
| <a id="retro-bowl-unlock-full-version"></a>[**Unlock Full Version**](patches/src/main/kotlin/app/rimixyz/patches/retrobowl/UnlockFullVersionPatch.kt) | Unlocks the Full Version (Unlimited) for free: team and player editor, weather effects, kickoff returns and 25 Coaching Credits. |

---

## The Catapult (com.byv.TheCatapult)

<img src="https://publicmetadata.co.uk/com.byv.TheCatapult" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=com.byv.TheCatapult)

**Supported versions:**

| 1.4.1 |
| :---: |

| Patch | Details |
|---|---|
| <a id="the-catapult-free-coins"></a>[**Free coins**](patches/src/main/kotlin/app/rimixyz/patches/thecatapult/FreeCoinsPatch.kt) | Makes the real-money coin packs (1,000 / 5,000 / 15,000 / 100,000) free: tapping a pack credits the coins locally without opening the Play billing flow. Pinned to the analyzed v1.4.1 build. |
| <a id="the-catapult-remove-ads"></a>[**Remove ads**](patches/src/main/kotlin/app/rimixyz/patches/thecatapult/RemoveAdsPatch.kt) | Removes interstitial and banner ads by blocking their load/show calls in the MAX plugin bridge, granting the local effect of the paid remove-ads purchase. Rewarded ads are untouched. |

---

## The Couple (Days in Love) (com.ibillstudio.thedaycouple)

<img src="https://publicmetadata.co.uk/com.ibillstudio.thedaycouple" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=com.ibillstudio.thedaycouple)

**Supported versions:**

| v4.0.11 |
| :---: |

| Patch | Details |
|---|---|
| <a id="the-couple-days-in-love-hide-trial-dialog"></a>[**Hide trial dialog**](patches/src/main/kotlin/app/rimixyz/patches/thedaycouple/UnlockPremiumPatch.kt) | Hides the subscription free-trial dialog shown when entering the app. |
| <a id="the-couple-days-in-love-unlock-premium"></a>[**Unlock premium**](patches/src/main/kotlin/app/rimixyz/patches/thedaycouple/UnlockPremiumPatch.kt) | Unlocks the Premium and Premium Plus states the app checks locally, including legacy feature gates and the digital album quota. |

---

## The Day Before (com.aboutjsp.thedaybefore)

<img src="https://publicmetadata.co.uk/com.aboutjsp.thedaybefore" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=com.aboutjsp.thedaybefore)

**Supported versions:**

| v5.3.0 |
| :---: |

| Patch | Details |
|---|---|
| <a id="the-day-before-remove-ads"></a>[**Remove ads**](patches/src/main/kotlin/app/rimixyz/patches/thedaybefore/RemoveAdsPatch.kt) | Removes ads by forcing the local remove-ads state that the app checks (sold separately as a one-time purchase). |
| <a id="the-day-before-unlock-premium"></a>[**Unlock premium**](patches/src/main/kotlin/app/rimixyz/patches/thedaybefore/UnlockPremiumPatch.kt) | Unlocks the premium subscription state (basic entitlement) the app checks through RevenueCat. |

---

## Video Downloader (video.downloader.videodownloader.tube)

<img src="https://publicmetadata.co.uk/video.downloader.videodownloader.tube" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=video.downloader.videodownloader.tube)

**Supported versions:**

| 1.49.0 |
| :---: |

| Patch | Details |
|---|---|
| <a id="video-downloader-unlock-premium"></a>[**Unlock premium**](patches/src/main/kotlin/app/rimixyz/patches/videodownloader/UnlockPremiumPatch.kt) | Grants the local premium/ad-free entitlement state the app reads (VIP banner locked until payment). |

---

## Wrestling Revolution (air.WRCareer)

<img src="https://publicmetadata.co.uk/air.WRCareer" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=air.WRCareer)

**Supported versions:**

| 2.150.64 |
| :---: |

| Patch | Details |
|---|---|
| <a id="wrestling-revolution-remove-yodo1-ads-and-analytics"></a>[**Remove Yodo1 ads and analytics**](patches/src/main/kotlin/app/rimixyz/patches/wrestlingrevolution/RemoveYodo1AdsAndAnalyticsPatch.kt) | Suppresses Yodo1 MAS banners, interstitials, rewarded videos, app-open ads (including SDK init preloads), and stops the bundled ThinkingData analytics tracker (c1.yodo1.com). Rewarded flows still grant their in-game reward. |
| <a id="wrestling-revolution-unlock-pro"></a>[**Unlock Pro**](patches/src/main/kotlin/app/rimixyz/patches/wrestlingrevolution/UnlockProPatch.kt) | Grants the Pro license locally by injecting a synthetic purchase into the Distriqt billing events. Unlocks the editor and the full career content. |

---

## XRecorder (videoeditor.videorecorder.screenrecorder)

<img src="https://publicmetadata.co.uk/videoeditor.videorecorder.screenrecorder" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=videoeditor.videorecorder.screenrecorder)

**Supported versions:**

| 2.5.6.1 |
| :---: |

| Patch | Details |
|---|---|
| <a id="xrecorder-disable-ads"></a>[**Disable ads**](patches/src/main/kotlin/app/rimixyz/patches/xrecorder/DisableAdsPatch.kt) | Blocks ads that appear when opening XRecorder. |
| <a id="xrecorder-disable-analytics-and-tracking"></a>[**Disable analytics and tracking**](patches/src/main/kotlin/app/rimixyz/patches/xrecorder/DisableAnalyticsAndTrackingPatch.kt) | Disables Firebase Analytics, Crashlytics, and advertising ID permissions. |
| <a id="xrecorder-disable-receipt-upload"></a>[**Disable receipt upload**](patches/src/main/kotlin/app/rimixyz/patches/xrecorder/DisableReceiptUploadPatch.kt) | Blocks subscription token uploads. Server-side entitlements stay unchanged. |
| <a id="xrecorder-disable-remote-config"></a>[**Disable remote config**](patches/src/main/kotlin/app/rimixyz/patches/xrecorder/DisableRemoteConfigPatch.kt) | Blocks Firebase Remote Config overrides for ads and the server address. |
| <a id="xrecorder-unlock-pro"></a>[**Unlock Pro**](patches/src/main/kotlin/app/rimixyz/patches/xrecorder/UnlockProPatch.kt) | Unlocks local Pro tools and ad-free mode. AI and credits still require server validation. Known issue: the Edit tab closed during testing on a Galaxy A15. |

---

## YourLife Simulator (com.holandastudios.yourlife)

<img src="https://publicmetadata.co.uk/com.holandastudios.yourlife" width="48" height="48" align="top" alt="">

**Status:** 📦 One-off / As-is&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Play Store](https://play.google.com/store/apps/details?id=com.holandastudios.yourlife)

**Supported versions:**

| 1.1.3 |
| :---: |

| Patch | Details |
|---|---|
| <a id="yourlife-simulator-free-store"></a>[**Free store**](patches/src/main/kotlin/app/rimixyz/patches/yourlife/FreeStorePatch.kt) | Makes every store item free: Play purchases are granted locally without a real purchase, and diamond-priced items skip the balance check and server confirmation. Do not combine with Remove paid content — choose one profile. |
| <a id="yourlife-simulator-remove-login"></a>[**Remove login**](patches/src/main/kotlin/app/rimixyz/patches/yourlife/BypassLoginPatch.kt) | Skips the account sign-in gate so the game opens without a Firebase account (intro and character creation entry are bypassed too; cloud save by account will not resolve). |
| <a id="yourlife-simulator-remove-paid-content"></a>[**Remove paid content**](patches/src/main/kotlin/app/rimixyz/patches/yourlife/RemovePaidPatch.kt) | Raw game: empties the store, disables Play and diamond purchases, and stops rewarded ads. Paid content stays locked instead of being granted. Do not combine with Unlock premium or Free store. |
| <a id="yourlife-simulator-unlock-all-trips"></a>[**Unlock all trips**](patches/src/main/kotlin/app/rimixyz/patches/yourlife/UnlockPremiumPatch.kt) | Counts every trip as owned, raising the passport stamps and the shop prestige travel score. Do not combine with Remove paid content. |
| <a id="yourlife-simulator-unlock-premium"></a>[**Unlock premium**](patches/src/main/kotlin/app/rimixyz/patches/yourlife/UnlockPremiumPatch.kt) | Unlocks the paid states the app checks locally: ad-free and rewarded ads (no-ads product and forever pass), double speed forever, and owned fin packs. Do not combine with Remove paid content — choose one profile. |

---

## Universal

| Patch | Details | Options |
|---|---|---|
| <a id="universal-spoof-install-source"></a>[**Spoof install source**](patches/src/main/kotlin/app/rimixyz/patches/shared/installer/SpoofInstallSourcePatch.kt) | Makes the app think it was installed from Google Play. Useful when an app blocks features because it detects a sideloaded install. | • Store to impersonate |
