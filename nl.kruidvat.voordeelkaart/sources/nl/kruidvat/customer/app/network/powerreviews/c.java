package nl.kruidvat.customer.app.network.powerreviews;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.m;
import l30.n;

/* JADX INFO: compiled from: PowerReviewsWriteController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001dB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ4\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/c;", "Lka0/a;", "Lnl/kruidvat/customer/app/network/powerreviews/a;", "config", "", "baseUrl", "<init>", "(Lnl/kruidvat/customer/app/network/powerreviews/a;Ljava/lang/String;)V", "Lnl/kruidvat/customer/app/network/powerreviews/Review;", "review", "Lnl/kruidvat/customer/app/network/powerreviews/ReviewVote$VoteType;", "voteType", "", "f", "(Lnl/kruidvat/customer/app/network/powerreviews/Review;Lnl/kruidvat/customer/app/network/powerreviews/ReviewVote$VoteType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contactEmail", "Lda0/q;", "flagType", "flagComment", "e", "(Lnl/kruidvat/customer/app/network/powerreviews/Review;Ljava/lang/String;Lda0/q;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lnl/kruidvat/customer/app/network/powerreviews/a;", "Lma0/d;", "c", "Ll30/m;", "d", "()Lma0/d;", "client", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c extends ka0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f52954e = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final PowerReviewConfig config;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m client;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.network.powerreviews.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PowerReviewsWriteController.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/c$a;", "", "<init>", "()V", "Lnl/kruidvat/customer/app/network/powerreviews/c;", "a", "()Lnl/kruidvat/customer/app/network/powerreviews/c;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final c a() {
            return new c(PowerReviewConfig.INSTANCE.a(nl.kruidvat.customer.app.core.b.a()), null, 2, 0 == true ? 1 : 0);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PowerReviewsWriteController.kt */
    @f(c = "nl.kruidvat.customer.app.network.powerreviews.PowerReviewsWriteController", f = "PowerReviewsWriteController.kt", l = {R.styleable.AppCompatTheme_colorBackgroundFloating}, m = "sendReviewFlag", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f52957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f52958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f52959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f52960d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f52961e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f52962f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f52963g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f52965i;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f52963g = obj;
            this.f52965i |= Integer.MIN_VALUE;
            return c.this.e(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.network.powerreviews.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PowerReviewsWriteController.kt */
    @f(c = "nl.kruidvat.customer.app.network.powerreviews.PowerReviewsWriteController", f = "PowerReviewsWriteController.kt", l = {25}, m = "sendReviewVote", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0825c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f52966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f52967b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f52968c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f52969d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f52970e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f52972g;

        C0825c(Continuation<? super C0825c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f52970e = obj;
            this.f52972g |= Integer.MIN_VALUE;
            return c.this.f(null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(PowerReviewConfig powerReviewConfig, String baseUrl) {
        super(baseUrl);
        s.i(baseUrl, "baseUrl");
        this.config = powerReviewConfig;
        this.client = n.b(new z30.a() { // from class: ma0.c
            @Override // z30.a
            public final Object invoke() {
                return nl.kruidvat.customer.app.network.powerreviews.c.c(this.f49685a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ma0.d c(c cVar) {
        return (ma0.d) cVar.a().b(ma0.d.class);
    }

    private final ma0.d d() {
        Object value = this.client.getValue();
        s.h(value, "getValue(...)");
        return (ma0.d) value;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(nl.kruidvat.customer.app.network.powerreviews.Review r13, java.lang.String r14, da0.q r15, java.lang.String r16, kotlin.coroutines.Continuation<? super java.lang.Boolean> r17) {
        /*
            r12 = this;
            r0 = r17
            boolean r1 = r0 instanceof nl.kruidvat.customer.app.network.powerreviews.c.b
            if (r1 == 0) goto L15
            r1 = r0
            nl.kruidvat.customer.app.network.powerreviews.c$b r1 = (nl.kruidvat.customer.app.network.powerreviews.c.b) r1
            int r2 = r1.f52965i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f52965i = r2
            goto L1a
        L15:
            nl.kruidvat.customer.app.network.powerreviews.c$b r1 = new nl.kruidvat.customer.app.network.powerreviews.c$b
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.f52963g
            java.lang.Object r2 = q30.b.f()
            int r3 = r1.f52965i
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L44
            if (r3 != r4) goto L3c
            java.lang.Object r13 = r1.f52960d
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r13 = r1.f52959c
            da0.q r13 = (da0.q) r13
            java.lang.Object r13 = r1.f52958b
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r13 = r1.f52957a
            nl.kruidvat.customer.app.network.powerreviews.Review r13 = (nl.kruidvat.customer.app.network.powerreviews.Review) r13
            l30.v.b(r0)     // Catch: java.lang.Exception -> Lac
            goto L9d
        L3c:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L44:
            l30.v.b(r0)
            if (r14 != 0) goto L4e
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.b.a(r5)     // Catch: java.lang.Exception -> Lac
            return r13
        L4e:
            nl.kruidvat.customer.app.network.powerreviews.a r0 = r12.config     // Catch: java.lang.Exception -> Lac
            if (r0 == 0) goto La0
            java.lang.Integer r0 = r0.getMerchantId()     // Catch: java.lang.Exception -> Lac
            if (r0 == 0) goto La0
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> Lac
            ma0.d r3 = r12.d()     // Catch: java.lang.Exception -> Lac
            java.lang.String r9 = r15.getApiValue()     // Catch: java.lang.Exception -> Lac
            java.lang.Integer r6 = r13.getUgcId()     // Catch: java.lang.Exception -> Lac
            java.lang.String r7 = java.lang.String.valueOf(r6)     // Catch: java.lang.Exception -> Lac
            java.lang.String r8 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> Lac
            nl.kruidvat.customer.app.network.powerreviews.ReviewFlag r6 = new nl.kruidvat.customer.app.network.powerreviews.ReviewFlag     // Catch: java.lang.Exception -> Lac
            r10 = r14
            r11 = r16
            r6.<init>(r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> Lac
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.l.a(r13)     // Catch: java.lang.Exception -> Lac
            r1.f52957a = r13     // Catch: java.lang.Exception -> Lac
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.l.a(r14)     // Catch: java.lang.Exception -> Lac
            r1.f52958b = r13     // Catch: java.lang.Exception -> Lac
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.l.a(r15)     // Catch: java.lang.Exception -> Lac
            r1.f52959c = r13     // Catch: java.lang.Exception -> Lac
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.l.a(r16)     // Catch: java.lang.Exception -> Lac
            r1.f52960d = r13     // Catch: java.lang.Exception -> Lac
            r1.f52961e = r0     // Catch: java.lang.Exception -> Lac
            r1.f52962f = r5     // Catch: java.lang.Exception -> Lac
            r1.f52965i = r4     // Catch: java.lang.Exception -> Lac
            java.lang.Object r0 = r3.b(r6, r1)     // Catch: java.lang.Exception -> Lac
            if (r0 != r2) goto L9d
            return r2
        L9d:
            gk0.y r0 = (gk0.y) r0     // Catch: java.lang.Exception -> Lac
            goto La1
        La0:
            r0 = 0
        La1:
            if (r0 == 0) goto Laa
            boolean r13 = r0.g()     // Catch: java.lang.Exception -> Lac
            if (r13 != r4) goto Laa
            goto Lab
        Laa:
            r4 = r5
        Lab:
            r5 = r4
        Lac:
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.b.a(r5)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.network.powerreviews.c.e(nl.kruidvat.customer.app.network.powerreviews.Review, java.lang.String, da0.q, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b A[Catch: Exception -> 0x0082, TRY_LEAVE, TryCatch #0 {Exception -> 0x0082, blocks: (B:12:0x002e, B:24:0x0075, B:27:0x007b, B:17:0x003d, B:19:0x0041, B:21:0x0047), top: B:33:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(nl.kruidvat.customer.app.network.powerreviews.Review r9, nl.kruidvat.customer.app.network.powerreviews.ReviewVote.VoteType r10, kotlin.coroutines.Continuation<? super java.lang.Boolean> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof nl.kruidvat.customer.app.network.powerreviews.c.C0825c
            if (r0 == 0) goto L13
            r0 = r11
            nl.kruidvat.customer.app.network.powerreviews.c$c r0 = (nl.kruidvat.customer.app.network.powerreviews.c.C0825c) r0
            int r1 = r0.f52972g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f52972g = r1
            goto L18
        L13:
            nl.kruidvat.customer.app.network.powerreviews.c$c r0 = new nl.kruidvat.customer.app.network.powerreviews.c$c
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f52970e
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f52972g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            java.lang.Object r9 = r0.f52967b
            nl.kruidvat.customer.app.network.powerreviews.ReviewVote$VoteType r9 = (nl.kruidvat.customer.app.network.powerreviews.ReviewVote.VoteType) r9
            java.lang.Object r9 = r0.f52966a
            nl.kruidvat.customer.app.network.powerreviews.Review r9 = (nl.kruidvat.customer.app.network.powerreviews.Review) r9
            l30.v.b(r11)     // Catch: java.lang.Exception -> L82
            goto L75
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            l30.v.b(r11)
            nl.kruidvat.customer.app.network.powerreviews.a r11 = r8.config     // Catch: java.lang.Exception -> L82
            if (r11 == 0) goto L78
            java.lang.Integer r11 = r11.getMerchantId()     // Catch: java.lang.Exception -> L82
            if (r11 == 0) goto L78
            int r11 = r11.intValue()     // Catch: java.lang.Exception -> L82
            ma0.d r2 = r8.d()     // Catch: java.lang.Exception -> L82
            nl.kruidvat.customer.app.network.powerreviews.ReviewVote r5 = new nl.kruidvat.customer.app.network.powerreviews.ReviewVote     // Catch: java.lang.Exception -> L82
            java.lang.Integer r6 = r9.getUgcId()     // Catch: java.lang.Exception -> L82
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.b.d(r11)     // Catch: java.lang.Exception -> L82
            r5.<init>(r10, r6, r7)     // Catch: java.lang.Exception -> L82
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.l.a(r9)     // Catch: java.lang.Exception -> L82
            r0.f52966a = r9     // Catch: java.lang.Exception -> L82
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.l.a(r10)     // Catch: java.lang.Exception -> L82
            r0.f52967b = r9     // Catch: java.lang.Exception -> L82
            r0.f52968c = r11     // Catch: java.lang.Exception -> L82
            r0.f52969d = r3     // Catch: java.lang.Exception -> L82
            r0.f52972g = r4     // Catch: java.lang.Exception -> L82
            java.lang.Object r11 = r2.a(r5, r0)     // Catch: java.lang.Exception -> L82
            if (r11 != r1) goto L75
            return r1
        L75:
            gk0.y r11 = (gk0.y) r11     // Catch: java.lang.Exception -> L82
            goto L79
        L78:
            r11 = 0
        L79:
            if (r11 == 0) goto L82
            boolean r9 = r11.g()     // Catch: java.lang.Exception -> L82
            if (r9 != r4) goto L82
            r3 = r4
        L82:
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.b.a(r3)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.network.powerreviews.c.f(nl.kruidvat.customer.app.network.powerreviews.Review, nl.kruidvat.customer.app.network.powerreviews.ReviewVote$VoteType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ c(PowerReviewConfig powerReviewConfig, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(powerReviewConfig, (i11 & 2) != 0 ? "https://writeservices.powerreviews.com" : str);
    }
}
