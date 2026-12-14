# mySnapgoals: Google Play listing

Everything to copy into Play Console. Images are in this folder.

- **App bundle:** `app/build/outputs/bundle/release/app-release.aab` (signed with the upload key, SHA-256 `CF:8E:9F:07:…:CE:12`)
- **Default language:** English (United States) `en-US`
- **Translation:** Spanish (United States) `es-US` (optionally also Spanish Latin America `es-419`, same text)

---

## 1. Main store listing

### App name (max 30)
- **en-US:** `mySnapgoals: Goals & Pomodoro`
- **es-US:** `mySnapgoals: Metas y Pomodoro`

### Short description (max 80)
- **en-US:** `Track goals, to-dos and focus time with Pomodoro. No account, no ads.`
- **es-US:** `Metas, tareas y Pomodoro en una app simple. Sin cuentas ni anuncios.`

### Full description (max 4000)

**en-US**

```
mySnapgoals helps you turn big goals into daily progress, without accounts, ads or distractions.

GOALS THAT FIT YOUR RHYTHM
Create daily, weekly, monthly, semester or yearly goals and log progress with a single tap. Each goal shows how far you are, so you always know what's left.

TO-DOS WITH DUE DATES
Add quick tasks with a due date. The Today view shows exactly what needs your attention now.

SEE YOUR PROGRESS
Day, week, month and year bars show at a glance how much you've completed and what's still pending.

FOCUS WITH POMODORO
A built-in Pomodoro timer with adjustable work time, short and long breaks, and long-break cycles. The timer keeps running in a notification with pause and resume, so you can leave the app and stay focused.

MAKE IT YOURS
Choose between Light, Dark, Pink and Coffee themes, pick a profile avatar, and use the app in English or Spanish.

PRIVATE BY DESIGN
• No account required
• No ads, no analytics, no tracking
• Your goals and tasks stay on your device

Built by labpb2v.
```

**es-US**

```
mySnapgoals te ayuda a convertir tus grandes metas en avance diario, sin cuentas, anuncios ni distracciones.

METAS A TU RITMO
Crea objetivos diarios, semanales, mensuales, semestrales o anuales y registra tu avance con un toque. Cada objetivo muestra cuánto llevas, para que siempre sepas lo que falta.

TAREAS CON FECHA LÍMITE
Agrega tareas rápidas con fecha límite. La vista Hoy te muestra exactamente lo que necesita tu atención ahora.

MIRA TU PROGRESO
Las barras de día, semana, mes y año te muestran de un vistazo cuánto has completado y qué sigue pendiente.

ENFÓCATE CON POMODORO
Un temporizador Pomodoro integrado, con tiempo de trabajo, descansos cortos y largos, y ciclos ajustables. El temporizador sigue corriendo en una notificación con pausa y reanudar, así puedes salir de la app sin perder el enfoque.

HAZLA TUYA
Elige entre los temas Claro, Oscuro, Rosado y Café, escoge un avatar y usa la app en español o inglés.

PRIVADA DESDE EL DISEÑO
• No necesitas cuenta
• Sin anuncios, sin analítica, sin rastreo
• Tus objetivos y tareas se quedan en tu dispositivo

Creada por labpb2v.
```

### Graphics
| Asset | File |
|---|---|
| App icon 512×512 | `icon-512.png` |
| Feature graphic 1024×500 | `feature-graphic-en.png` (en-US), `feature-graphic-es.png` (es-US) |
| Phone screenshots 1080×1920 (upload in order 1→4) | `screenshots-en/` (en-US), `screenshots-es/` (es-US) |

### Store settings
- **App or game:** App
- **Category:** Productivity
- **Tags (suggested):** Productivity, To-do list, Habit tracker, Time management
- **Email:** `support@labpb2v.com`
- **Website:** `https://labpb2v.com`
- **Phone:** leave empty

---

## 2. App content (Policy → App content)

### Privacy policy
`https://labpb2v.com/mysnapgoals/privacy/`

### Ads
**No**, my app does not contain ads.

### App access
**All functionality in my app is available without any access restrictions.** (No login.)

### Content rating (IARC questionnaire)
- Category: **Utility, Productivity, Communication, or Other**
- Violence, sexuality, language, controlled substances, gambling: **No** to all
- Does the app allow users to interact or exchange content? **No**
- Does the app share the user's location with others? **No**
- Does the app allow purchases of digital goods? **No**
- Expected result: **Everyone / PEGI 3**

### Target audience and content
- Age groups: **18 and over** (recommended; selecting under 13 triggers the stricter Families policy)
- Appeals to children? **No**

### Data safety
- Does your app collect or share any of the required user data types? **No**
  (Goals, tasks and settings are stored only on the device and never sent anywhere, which Google does not count as "collected".)
- Result shown on the store: "No data collected" and "No data shared with third parties".

### Foreground service permissions (Policy → App content → Foreground service permissions)
- Permission: `FOREGROUND_SERVICE_SPECIAL_USE`
- Task type: **Other**
- Description:

```
mySnapgoals includes a Pomodoro focus timer. When the user taps Start, the app runs a countdown (default 25 minutes of work followed by breaks) that must keep running and stay visible while the user leaves the app to work. The foreground service shows the remaining time in an ongoing notification with Pause/Resume, and stops when the user stops or resets the timer, or when the session ends. It plays no media and does not run unless the user starts the timer.
```

- Video link: a short screen recording (20–30 s) showing: open Pomodoro → tap Start → leave the app → pull down the notification with the countdown and Pause. Upload it to YouTube as **Unlisted** and paste the link.

### Other declarations
- News app: **No**
- Government app: **No**
- Financial features: **My app doesn't provide any financial features**
- Health apps: **No health features**

---

## 3. Release

1. **Testing → Closed testing → Create track** (or use "Alpha").
2. **Testers:** create an email list with at least **12 testers** (their Google account emails). They must accept the invite link and keep the app installed.
3. **Create new release** → upload `app-release.aab` → release name `1.0.0 (1)` → release notes:
   - en-US: `First release: goals, to-dos, progress bars and Pomodoro timer.`
   - es-US: `Primera versión: objetivos, tareas, barras de progreso y temporizador Pomodoro.`
4. **Countries:** United States (add more anytime).
5. **Price:** Free.
6. Send for review. After **14 days with 12+ testers**, apply for production access from the Dashboard.
