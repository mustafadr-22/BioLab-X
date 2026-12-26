# BioLab X – Independent Medical Laboratory Learning Prototype

## Contents
- `index.html`: responsive Arabic RTL prototype with 16 departments and 678 listed tests.
- `admin.html`: shortcut to the prototype admin dashboard (`index.html#admin`).

## Included
- Searchable test library and educational overview cards.
- CBC virtual workflow simulation with synthetic data.
- Clinical case cards and a quiz with per-question feedback.
- Printable educational certificate after a passing score (80%).
- Local progress and local message/admin demo.
- Owner credit: MUSTAFA M HADI; medical page handle: @info_medic7.

## Important limitations
This is a static front-end prototype. It does not include a secure server, user accounts, shared database, real visitor analytics, cloud message inbox, or verifiable certificates. Browser-local messages and counters remain on the same browser and are not private server-side submissions. `admin.html` is only a navigation shortcut and is NOT a secure admin login. Do not publish private messages or sensitive patient information through this prototype.

The 678 catalogue entries are a broad index. The initial core tests have richer educational content; many additional entries are overview records and still require individual scientific review, exact SOPs, instrument-specific IFUs, and source-verified age/sex/pregnancy-specific reference intervals. Do not use generic placeholder text as an operational procedure. Reference intervals vary by method, instrument, population, age, sex, and physiological status. Always use the performing laboratory's validated interval and critical-result policy.

## Suggested reference sources
- WHO Laboratory Quality Management System: https://www.who.int/publications/i/item/9789241548274
- CLSI Standards: https://clsi.org/standards/
- Mayo Clinic Laboratories Test Catalog: https://www.mayocliniclabs.com/test-catalog
- ARUP Consult: https://arupconsult.com/

## Run locally
Open `index.html` in a modern browser. For the admin prototype, open `admin.html`.

## تحديث 22-12-2026
- إزالة عنصر التذييل الجانبي الذي كان يزاحم عناصر التنقل على الشاشات الصغيرة.
- إضافة واجهة تعريفية باسم BioLab X وتوقيع MUSTAFA M HADI ورابط @info_medic7.
- إضافة فصل أساسيات سحب الدم الوريدي مع مبادئ تعريف المريض، مكافحة العدوى، ترتيب الأنابيب، الوسم والنقل، ومراجع WHO وCLSI.
- إضافة مسارات محاكاة تعليمية خاصة بكل تخصص/تحليل، تتضمن استقبال العينة والتحضير والجهاز وضبط الجودة والتفسير وإصدار التقرير. هذه محاكاة تفاعلية ثنائية الأبعاد وليست بيئة VR ثلاثية الأبعاد أو بديلاً عن SOP/IFU.
- تحديث الاختبار العام إلى 50 سؤالاً في المحاولة الواحدة من بنك أسئلة أكبر، مع ترتيب متغير، ومراجعة الأخطاء والإجابات والتفسيرات، وإعادة اختبار.
- إضافة اختبار سريري منفصل من حالات متنوعة، مع مراجعة الإجابات وشهادة تعليمية عند النجاح.
- الشهادات محلية تعليمية وغير معتمدة مهنياً ولا يوجد تحقق إلكتروني عام في هذه النسخة.


## بوابة الإدارة
أزيل رابط الإدارة من القائمة العامة والتذييل. للوصول افتح admin.html، وأنشئ كلمة مرور عند أول دخول. كلمة المرور لا تحفظ كنص صريح بل يحفظ تجزؤ محلي في متصفح هذا الجهاز. هذه حماية واجهة محلية فقط؛ لا تعتبر حماية حقيقية عند النشر العام لأن ملفات HTML وبيانات المتصفح يمكن فحصها. للإطلاق يجب إضافة مصادقة خادمية وصلاحيات على قاعدة البيانات وواجهات API.


## إصلاح بوابة الإدارة
تم توحيد قفل الإدارة في بوابة واحدة. افتح admin.html أو index.html#admin، ثم أدخل رمز المالك. هذه حماية محلية فقط وليست مصادقة خادمية.

## Reference interval coverage update – 22-12-2026
- Added a structured reference-interval/expected-result card to every test detail page.
- Added explicit adult examples for CBC, HbA1c, fasting glucose, creatinine, TSH, ferritin, prolactin, lipid profile, urinalysis, stool microscopy, blood culture, and PCR.
- For qualitative tests, the card displays the expected qualitative outcome rather than inventing numeric intervals.
- For the remaining catalogue entries, the card identifies the required age/sex/pregnancy strata and explicitly requires a method-/instrument-specific verified interval. This is a coverage scaffold, not a claim that 678 individually verified pediatric/adult intervals have already been researched. Numeric intervals must be verified test-by-test against the performing laboratory's method and authoritative catalog before clinical use.

## Admin navigation fix
- `admin.html` now sets the local owner session and routes to `index.html#admin`.
- `index.html` checks the session before showing the owner gate; a successful session opens the dashboard instead of showing a second conflicting gate.
- This is still a front-end demonstration lock. The owner code is present in client-side files and must not be treated as secure authentication for a public deployment. A real public launch requires server-side authentication and server-side authorization for admin APIs/data.

## Public deployment
This archive is a static site bundle. To obtain a public URL, publish the `biolabx` folder to a static hosting provider (for example GitHub Pages or Cloudflare Pages). This makes the learning interface public, but does not create secure accounts, a private admin inbox, cloud analytics, or protected certificates. Those require a backend and database before launch.


## المختبر ثلاثي الأبعاد التفاعلي
افتح `index.html` ثم اختر «المختبر ثلاثي الأبعاد» من القائمة. لا يحتاج إلى تثبيت تطبيق أو مكتبة خارجية أو اتصال بخدمة خارجية. يتضمن مشهداً ثلاثي الأبعاد مبنياً بتحويلات CSS، ومحطات تفاعلية لمسار العينة: الاستقبال، استلام العينة، التحضير والطرد المركزي، الجهاز وضبط الجودة، والفحص المجهري، ثم تقرير تدريبي اصطناعي. يمكن تدوير المشهد وتكبيره بالماوس أو اللمس.

هذه نسخة أولية تفاعلية بمنظور 3D داخل المتصفح وليست محرك ألعاب WebGL/Unity ولا نموذجاً طبياً سريرياً معتمداً. بيانات المرضى والنتائج اصطناعية. لا تستخدم للتشخيص أو لتدريب عملي مستقل.


## تحديث 22-12-2026: مشهد WebGL وسجل الشهادات
- أضيف مشهد هندسي ثلاثي الأبعاد مرسوم محلياً باستخدام WebGL داخل الصفحة، دون مكتبة خارجية أو تطبيق منفصل.
- يمكن تدوير المشهد بالسحب، واستخدام أزرار التدوير والتكبير، ثم فتح محطات التدريب من النقاط التفاعلية.
- أضيف سجل شهادات محلي: اسم المتدرب، التقييم، الدرجة، رقم الشهادة، والتاريخ، مع إحصاء العدد ومعدل الدرجات وتصدير CSV من لوحة الإدارة.
- السجل والإحصاءات محلية في نفس المتصفح والجهاز فقط. لا تنتقل بيانات الشهادات من أجهزة الزوار إلى جهاز المالك قبل ربط Backend وقاعدة بيانات ومصادقة خادمية.
- المشهد WebGL هندسي تعليمي أولي وليس نموذجاً هندسياً مطابقاً لأجهزة شركة مصنعة؛ المحطات والإجراءات التدريبية تبقى محاكاة اصطناعية.


## تحديث الحركة ثلاثية الأبعاد
- إضافة حركة منظور الشخص الأول داخل مشهد WebGL مع انتقال كاميرا سلس بين مواقع محطات الاستقبال والعينات والطرد المركزي والمحلل والمجهر.
- دعم مفاتيح WASD والأسهم، وأزرار الاتجاه على الشاشة، وسحب المشهد لتغيير اتجاه النظر.
- عند الضغط على محطة عمل، ينتقل منظور المتدرب إليها قبل فتح لوحة المهمة.
- قائمة المختبر ثلاثي الأبعاد تعرض فحوص التخصص المحدد من الموسوعة، مع تغيّر مجموعة الأجهزة التعليمية ومحتوى محطات العمل بحسب التخصص.
- هذا إصدار تدريبي تفاعلي: بعض الفحوص تشترك في مسارات تخصصية عامة، ولا يعني ذلك أن كل فحص من الفهرس أصبح له نموذج جهاز أو بروتوكول فريد بعد. يلزم استكمال النماذج والإجراءات لكل فحص على حدة قبل وصفه بأنه محاكاة فردية كاملة.
- اختبر على Chrome حديث مع تفعيل تسريع الرسوميات/WebGL.


## Public-release security gate – 23-12-2026
- Removed the hard-coded owner code from the public client bundle.
- Disabled the browser-only admin gate and replaced `admin.html` with a safe temporary notice.
- The admin dashboard must remain disabled until server-side authentication and owner authorization are integrated with the backend.
- Do not re-enable admin by adding a password to HTML or JavaScript.


Scientific content update: reviewed test-specific profiles are being expanded in audited batches; reference intervals must always follow the local validated method and reagent IFU.


## تحديث التطوير – 24-12-2026
هذه الإضافات موجودة حالياً على فرع التطوير `feature/learner-progress-tracking` وطلب الدمج رقم 1، ولم تُنشر على GitHub Pages بعد.

- ربط أحداث التعلم في `learning_events`: فتح التحليل، بدء/إكمال المحاكاة، بدء/إكمال الاختبار، وعرض الشهادة.
- ربط تقدم Medical Quest بمسار الإدارة، بما يشمل المرحلة الحالية، نسبة الإنجاز، XP، الشارات، وعدد المحاولات.
- إضافة معرض صور مجهرية داخل صفحات تفاصيل التحاليل بحسب التخصص، مع روابط المصدر وبيانات المؤلف/الترخيص. الصور مأخوذة من Wikimedia Commons، ويجب الرجوع إلى صفحة كل ملف عند إعادة الاستخدام.
- توسيع `clinical-atlas.html` ليشمل رواسب البول، لطاخة الدم، الأحياء المجهرية، الطفيليات، صور H&E، وصور الرحلان الكهربائي.
- إضافة تحدي نسيجي من 6 أسئلة، ورفع الحالات السريرية إلى 10 حالات تدريبية، وإضافة محاكاة Levey–Jennings وقواعد Westgard.
- تمت تهيئة بيانات Supabase المنشورة: 25 سجل أطلس مجهري، 13 حالة سريرية، و10 سيناريوهات QC.
- لوحة الإدارة تعرض تقدم المتعلم مع المرحلة والإنجاز وXP والشارات والمحاولات وأفضل نتيجة، مع استبعاد سجلات حفظ التقدم من عدّ محاولات الاختبار.

**التحقق:** تم فحص صياغة JavaScript للملفات المعدلة، والتحقق من سياسات RLS وعدادات البيانات في Supabase. يلزم اختبار فعلي من المتصفح والهاتف قبل دمج الفرع والنشر. لا تعتبر الصور أو الحالات أو المحاكاة بديلاً عن SOP أو التدريب والإشراف المختبري.


## مراجعة الجودة – 25-12-2026
- تم تدقيق سجل التحاليل في الواجهة الرئيسية: 316 تحليلًا، دون تكرار في رموز التحاليل أو أسمائها.
- تم تدقيق أطلس الصور: 39 مرجعًا بصريًا ضمن 9 مجموعات، بعد إزالة 3 صور مكررة كانت تظهر في مجموعتي الدم والمصل/البلازما.
- تم فحص صياغة JavaScript المضمنة في صفحات المنصة الخمس: الصفحة الرئيسية، الإدارة، الأطلس المجهري، ورقة المختبر، وMedical Quest.
- تم التحقق من وجود صفحات الروابط الداخلية المستخدمة في التنقل.
- هذه مراجعة ساكنة للكود والبيانات؛ لا تُعد اختبارًا حيًا لكل تفاعل أو تحققًا بصريًا من كل صورة خارجية.


## BioLab World – 26-12-2026
- Added `world.html`, a standalone, mobile-friendly gamified laboratory hub linked from the main navigation and home hero.
- Includes five introductory educational missions (sample reception, microscopy, CBC, PCR, and QC), a daily challenge, XP, six learner ranks, and achievement badges.
- Learner progress is stored locally in the same browser using the isolated key `blx_world_profile_v1`; it does not overwrite the existing assessment, certificate, or learner-profile data.
- The 3D-style room is a lightweight CSS perspective scene and is a first gameplay layer, not a full WebGL game engine. The existing advanced 3D laboratory remains available from the main platform.
- All scenarios use synthetic educational data. The game is free and has no required account, paid API, or external runtime library.
