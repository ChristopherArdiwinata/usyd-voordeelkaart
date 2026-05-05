package nl;

import com.adyen.checkout.ui.core.internal.data.model.AddressItem;
import com.adyen.threeds2.R;
import f70.k;
import f70.k0;
import f70.o0;
import h70.g;
import i70.i;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import z30.p;

/* JADX INFO: compiled from: DefaultAddressRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 02\u00020\u0001:\u0001\u001bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00132\u0006\u0010\t\u001a\u00020\bH\u0082@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0016\u0010\u0017J2\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0082@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u0010J\u001f\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R&\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b \u0010%R \u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010!R&\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b\u001d\u0010%R<\u0010/\u001a*\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140+j\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014`,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00061"}, d2 = {"Lnl/c;", "Lnl/a;", "Lnl/b;", "addressService", "Lf70/k0;", "coroutineDispatcher", "<init>", "(Lnl/b;Lf70/k0;)V", "Ljava/util/Locale;", "shopperLocale", "", "countryCode", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "k", "(Ljava/util/Locale;Ljava/lang/String;Lf70/o0;)V", "j", "(Ljava/util/Locale;Lf70/o0;)V", "Ll30/u;", "", "Lcom/adyen/checkout/ui/core/internal/data/model/AddressItem;", "l", "(Ljava/util/Locale;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "(Ljava/util/Locale;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "a", "Lnl/b;", "b", "Lf70/k0;", "Lh70/g;", "c", "Lh70/g;", "statesChannel", "Li70/g;", "Li70/g;", "()Li70/g;", "statesFlow", "e", "countriesChannel", "f", "countriesFlow", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "g", "Ljava/util/HashMap;", "cache", "h", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List<ol.d> f52818i = u.q(ol.d.BR, ol.d.CA, ol.d.US);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final nl.b addressService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k0 coroutineDispatcher;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final g<List<AddressItem>> statesChannel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.g<List<AddressItem>> statesFlow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final g<List<AddressItem>> countriesChannel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final i70.g<List<AddressItem>> countriesFlow;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, List<AddressItem>> cache;

    /* JADX INFO: compiled from: DefaultAddressRepository.kt */
    @f(c = "com.adyen.checkout.ui.core.internal.data.api.DefaultAddressRepository$fetchCountryList$1", f = "DefaultAddressRepository.kt", l = {R.styleable.AppCompatTheme_selectableItemBackgroundBorderless}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52826a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Locale f52828c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Locale locale, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f52828c = locale;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return c.this.new b(this.f52828c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objL;
            List listN;
            Object objF = q30.b.f();
            int i11 = this.f52826a;
            if (i11 == 0) {
                v.b(obj);
                c cVar = c.this;
                Locale locale = this.f52828c;
                this.f52826a = 1;
                objL = cVar.l(locale, this);
                if (objL == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                objL = ((l30.u) obj).getValue();
            }
            c cVar2 = c.this;
            if (l30.u.e(objL) == null) {
                listN = (List) objL;
                if (!listN.isEmpty()) {
                    cVar2.cache.put("countries", listN);
                }
            } else {
                listN = u.n();
            }
            c.this.countriesChannel.a(listN);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: nl.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultAddressRepository.kt */
    @f(c = "com.adyen.checkout.ui.core.internal.data.api.DefaultAddressRepository$fetchStateList$1", f = "DefaultAddressRepository.kt", l = {R.styleable.AppCompatTheme_editTextColor}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class C0818c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52829a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Locale f52831c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f52832d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0818c(Locale locale, String str, Continuation<? super C0818c> continuation) {
            super(2, continuation);
            this.f52831c = locale;
            this.f52832d = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return c.this.new C0818c(this.f52831c, this.f52832d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0818c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objM;
            List listN;
            Object objF = q30.b.f();
            int i11 = this.f52829a;
            if (i11 == 0) {
                v.b(obj);
                c cVar = c.this;
                Locale locale = this.f52831c;
                String str = this.f52832d;
                this.f52829a = 1;
                objM = cVar.m(locale, str, this);
                if (objM == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                objM = ((l30.u) obj).getValue();
            }
            c cVar2 = c.this;
            String str2 = this.f52832d;
            if (l30.u.e(objM) == null) {
                listN = (List) objM;
                if (!listN.isEmpty()) {
                    cVar2.cache.put(str2, listN);
                }
            } else {
                listN = u.n();
            }
            c.this.statesChannel.a(listN);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultAddressRepository.kt */
    @f(c = "com.adyen.checkout.ui.core.internal.data.api.DefaultAddressRepository", f = "DefaultAddressRepository.kt", l = {R.styleable.AppCompatTheme_windowActionModeOverlay}, m = "getCountries-gIAlu-s")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f52833a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f52835c;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f52833a = obj;
            this.f52835c |= Integer.MIN_VALUE;
            Object objL = c.this.l(null, this);
            return objL == q30.b.f() ? objL : l30.u.a(objL);
        }
    }

    /* JADX INFO: compiled from: DefaultAddressRepository.kt */
    @f(c = "com.adyen.checkout.ui.core.internal.data.api.DefaultAddressRepository", f = "DefaultAddressRepository.kt", l = {127}, m = "getStates-0E7RQCE")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f52836a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f52838c;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f52836a = obj;
            this.f52838c |= Integer.MIN_VALUE;
            Object objM = c.this.m(null, null, this);
            return objM == q30.b.f() ? objM : l30.u.a(objM);
        }
    }

    public c(nl.b addressService, k0 coroutineDispatcher) {
        s.i(addressService, "addressService");
        s.i(coroutineDispatcher, "coroutineDispatcher");
        this.addressService = addressService;
        this.coroutineDispatcher = coroutineDispatcher;
        g<List<AddressItem>> gVarA = pf.c.a();
        this.statesChannel = gVarA;
        this.statesFlow = i.S(gVarA);
        g<List<AddressItem>> gVarA2 = pf.c.a();
        this.countriesChannel = gVarA2;
        this.countriesFlow = i.S(gVarA2);
        this.cache = new HashMap<>();
    }

    private final void j(Locale shopperLocale, o0 coroutineScope) {
        k.d(coroutineScope, this.coroutineDispatcher, null, new b(shopperLocale, null), 2, null);
    }

    private final void k(Locale shopperLocale, String countryCode, o0 coroutineScope) {
        k.d(coroutineScope, this.coroutineDispatcher, null, new C0818c(shopperLocale, countryCode, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.util.Locale r10, kotlin.coroutines.Continuation<? super l30.u<? extends java.util.List<com.adyen.checkout.ui.core.internal.data.model.AddressItem>>> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof nl.c.d
            if (r0 == 0) goto L13
            r0 = r11
            nl.c$d r0 = (nl.c.d) r0
            int r1 = r0.f52835c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f52835c = r1
            goto L18
        L13:
            nl.c$d r0 = new nl.c$d
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f52833a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f52835c
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            l30.v.b(r11)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            goto L9c
        L29:
            r10 = move-exception
            goto La3
        L2c:
            r10 = move-exception
            goto Lae
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            l30.v.b(r11)
            l30.u$a r11 = l30.u.INSTANCE     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            sf.a r11 = sf.a.DEBUG     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            sf.b$a r2 = sf.b.INSTANCE     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            sf.b r4 = r2.a()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            boolean r4 = r4.b(r11)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            if (r4 == 0) goto L88
            java.lang.Class<nl.c> r4 = nl.c.class
            java.lang.String r4 = r4.getName()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            kotlin.jvm.internal.s.f(r4)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            r5 = 36
            r6 = 2
            r7 = 0
            java.lang.String r5 = x60.r.g1(r4, r5, r7, r6, r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            r8 = 46
            java.lang.String r5 = x60.r.c1(r5, r8, r7, r6, r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            int r6 = r5.length()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            if (r6 != 0) goto L68
            goto L6e
        L68:
            java.lang.String r4 = "Kt"
            java.lang.String r4 = x60.r.I0(r5, r4)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
        L6e:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            r5.<init>()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            java.lang.String r6 = "CO."
            r5.append(r6)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            r5.append(r4)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            sf.b r2 = r2.a()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            java.lang.String r5 = "getting country list"
            r2.a(r11, r4, r5, r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
        L88:
            nl.b r11 = r9.addressService     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            java.lang.String r10 = r10.toLanguageTag()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            java.lang.String r2 = "toLanguageTag(...)"
            kotlin.jvm.internal.s.h(r10, r2)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            r0.f52835c = r3     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            java.lang.Object r11 = r11.b(r10, r0)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            if (r11 != r1) goto L9c
            return r1
        L9c:
            java.util.List r11 = (java.util.List) r11     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            java.lang.Object r10 = l30.u.b(r11)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2c
            return r10
        La3:
            l30.u$a r11 = l30.u.INSTANCE
            java.lang.Object r10 = l30.v.a(r10)
            java.lang.Object r10 = l30.u.b(r10)
            return r10
        Lae:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.c.l(java.util.Locale, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(java.util.Locale r10, java.lang.String r11, kotlin.coroutines.Continuation<? super l30.u<? extends java.util.List<com.adyen.checkout.ui.core.internal.data.model.AddressItem>>> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof nl.c.e
            if (r0 == 0) goto L13
            r0 = r12
            nl.c$e r0 = (nl.c.e) r0
            int r1 = r0.f52838c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f52838c = r1
            goto L18
        L13:
            nl.c$e r0 = new nl.c$e
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f52836a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f52838c
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            l30.v.b(r12)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            goto Lac
        L2a:
            r10 = move-exception
            goto Lb3
        L2d:
            r10 = move-exception
            goto Lbe
        L30:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L38:
            l30.v.b(r12)
            l30.u$a r12 = l30.u.INSTANCE     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            sf.a r12 = sf.a.DEBUG     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            sf.b$a r2 = sf.b.INSTANCE     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            sf.b r4 = r2.a()     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            boolean r4 = r4.b(r12)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            if (r4 == 0) goto L98
            java.lang.Class<nl.c> r4 = nl.c.class
            java.lang.String r4 = r4.getName()     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            kotlin.jvm.internal.s.f(r4)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            r5 = 36
            r6 = 2
            r7 = 0
            java.lang.String r5 = x60.r.g1(r4, r5, r7, r6, r7)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            r8 = 46
            java.lang.String r5 = x60.r.c1(r5, r8, r7, r6, r7)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            int r6 = r5.length()     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            if (r6 != 0) goto L69
            goto L6f
        L69:
            java.lang.String r4 = "Kt"
            java.lang.String r4 = x60.r.I0(r5, r4)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
        L6f:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            r5.<init>()     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            java.lang.String r6 = "CO."
            r5.append(r6)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            r5.append(r4)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            sf.b r2 = r2.a()     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            r5.<init>()     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            java.lang.String r6 = "getting state list for "
            r5.append(r6)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            r5.append(r11)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            r2.a(r12, r4, r5, r7)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
        L98:
            nl.b r12 = r9.addressService     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            java.lang.String r10 = r10.toLanguageTag()     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            java.lang.String r2 = "toLanguageTag(...)"
            kotlin.jvm.internal.s.h(r10, r2)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            r0.f52838c = r3     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            java.lang.Object r12 = r12.c(r10, r11, r0)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            if (r12 != r1) goto Lac
            return r1
        Lac:
            java.util.List r12 = (java.util.List) r12     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            java.lang.Object r10 = l30.u.b(r12)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2d
            return r10
        Lb3:
            l30.u$a r11 = l30.u.INSTANCE
            java.lang.Object r10 = l30.v.a(r10)
            java.lang.Object r10 = l30.u.b(r10)
            return r10
        Lbe:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.c.m(java.util.Locale, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // nl.a
    public void a(Locale shopperLocale, o0 coroutineScope) {
        s.i(shopperLocale, "shopperLocale");
        s.i(coroutineScope, "coroutineScope");
        List<AddressItem> list = this.cache.get("countries");
        if (list != null) {
            h70.k.b(this.countriesChannel.a(list));
        } else {
            j(shopperLocale, coroutineScope);
        }
    }

    @Override // nl.a
    public i70.g<List<AddressItem>> b() {
        return this.countriesFlow;
    }

    @Override // nl.a
    public i70.g<List<AddressItem>> c() {
        return this.statesFlow;
    }

    @Override // nl.a
    public void d(Locale shopperLocale, String countryCode, o0 coroutineScope) {
        s.i(shopperLocale, "shopperLocale");
        s.i(coroutineScope, "coroutineScope");
        boolean zContains = f52818i.contains(ol.d.INSTANCE.a(countryCode));
        if (countryCode == null || countryCode.length() == 0 || !zContains) {
            this.statesChannel.a(u.n());
            return;
        }
        List<AddressItem> list = this.cache.get(countryCode);
        if (list != null) {
            h70.k.b(this.statesChannel.a(list));
        } else {
            k(shopperLocale, countryCode, coroutineScope);
        }
    }

    public /* synthetic */ c(nl.b bVar, k0 k0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i11 & 2) != 0 ? sf.e.f69090a.b() : k0Var);
    }
}
