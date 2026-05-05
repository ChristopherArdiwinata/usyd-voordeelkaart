package je0;

import com.adyen.threeds2.R;
import e8.d;
import kotlin.AbstractC1912e0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: KVLoyaltyCardWidget.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lje0/c;", "Lf8/e0;", "<init>", "()V", "Landroid/content/Context;", "context", "Ld8/s;", "id", "Ll30/j0;", "i", "(Landroid/content/Context;Ld8/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c extends AbstractC1912e0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f41936g = AbstractC1912e0.f27643e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final d.a<String> f41937h = new d.a<>("widgetDestination");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f41938i = "openLoyaltyCardBottomSheet";

    /* JADX INFO: renamed from: je0.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KVLoyaltyCardWidget.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0086D¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lje0/c$a;", "", "<init>", "()V", "Le8/d$a;", "", "widgetDestinationKey", "Le8/d$a;", "b", "()Le8/d$a;", "widgetDestinationAction", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return c.f41938i;
        }

        public final d.a<String> b() {
            return c.f41937h;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: KVLoyaltyCardWidget.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.widget.KVLoyaltyCardWidget", f = "KVLoyaltyCardWidget.kt", l = {R.styleable.AppCompatTheme_colorButtonNormal}, m = "provideGlance", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f41939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f41940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f41941c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f41943e;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f41941c = obj;
            this.f41943e |= Integer.MIN_VALUE;
            return c.this.i(null, null, this);
        }
    }

    public c() {
        super(0, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlin.AbstractC1912e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object i(android.content.Context r5, d8.s r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof je0.c.b
            if (r0 == 0) goto L13
            r0 = r7
            je0.c$b r0 = (je0.c.b) r0
            int r1 = r0.f41943e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f41943e = r1
            goto L18
        L13:
            je0.c$b r0 = new je0.c$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f41941c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f41943e
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2d:
            java.lang.Object r5 = r0.f41940b
            d8.s r5 = (d8.s) r5
            java.lang.Object r5 = r0.f41939a
            android.content.Context r5 = (android.content.Context) r5
            l30.v.b(r7)
            goto L57
        L39:
            l30.v.b(r7)
            je0.b r7 = je0.b.f41933a
            z30.p r7 = r7.b()
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.l.a(r5)
            r0.f41939a = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.l.a(r6)
            r0.f41940b = r5
            r0.f41943e = r3
            java.lang.Object r5 = kotlin.C1915f0.a(r4, r7, r0)
            if (r5 != r1) goto L57
            return r1
        L57:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: je0.c.i(android.content.Context, d8.s, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
