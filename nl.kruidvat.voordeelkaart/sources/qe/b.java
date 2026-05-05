package qe;

import com.adyen.checkout.card.internal.data.model.BinLookupResponse;
import com.adyen.checkout.card.internal.data.model.Brand;
import com.adyen.checkout.card.internal.data.model.DetectedCardType;
import com.adyen.threeds2.R;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.modiface.mfecommon.utils.h;
import f70.k;
import f70.o0;
import h70.g;
import i70.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import re.a;
import sf.CardBrand;
import sf.b;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: DefaultDetectCardTypeRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001*B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JI\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\"JH\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0004\b#\u0010$JB\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0004\b&\u0010$J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b2\u0006\u0010'\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)JI\u0010*\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b*\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R \u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000b0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R&\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000b028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b,\u00105R0\u0010;\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001e07j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001e`88\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lqe/b;", "Lqe/c;", "Lbg/b;", "cardEncryptor", "Lqe/a;", "binLookupService", "<init>", "(Lbg/b;Lqe/a;)V", "", "cardNumber", "publicKey", "", "Lsf/c;", "supportedCardBrands", "clientKey", "Lf70/o0;", "coroutineScope", "type", "Ll30/j0;", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lf70/o0;Ljava/lang/String;)V", "Lcom/adyen/checkout/card/internal/data/model/a;", "f", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "cardBrand", "k", "(Lsf/c;Ljava/util/List;)Lcom/adyen/checkout/card/internal/data/model/a;", "", "n", "(Ljava/lang/String;)Z", "Lre/a;", "i", "(Ljava/lang/String;)Lre/a;", "j", "(Ljava/lang/String;)Ljava/lang/String;", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/card/internal/data/model/BinLookupResponse;", "l", "binLookupResponse", "m", "(Lcom/adyen/checkout/card/internal/data/model/BinLookupResponse;)Ljava/util/List;", "a", "Lbg/b;", "b", "Lqe/a;", "Lh70/g;", "c", "Lh70/g;", "_detectedCardTypesFlow", "Li70/g;", "d", "Li70/g;", "()Li70/g;", "detectedCardTypesFlow", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "e", "Ljava/util/HashMap;", "cachedBinLookup", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements qe.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set<CardBrand> f63078g = a1.e(new CardBrand(sf.d.BCMC));

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final bg.b cardEncryptor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a binLookupService;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final g<List<DetectedCardType>> _detectedCardTypesFlow;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.g<List<DetectedCardType>> detectedCardTypesFlow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, re.a> cachedBinLookup;

    /* JADX INFO: renamed from: qe.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultDetectCardTypeRepository.kt */
    @f(c = "com.adyen.checkout.card.internal.data.api.DefaultDetectCardTypeRepository", f = "DefaultDetectCardTypeRepository.kt", l = {ModuleDescriptor.MODULE_VERSION}, m = "fetch")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0979b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f63084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f63085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f63086c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f63088e;

        C0979b(Continuation<? super C0979b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f63086c = obj;
            this.f63088e |= Integer.MIN_VALUE;
            return b.this.g(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: DefaultDetectCardTypeRepository.kt */
    @f(c = "com.adyen.checkout.card.internal.data.api.DefaultDetectCardTypeRepository$fetchFromNetwork$2", f = "DefaultDetectCardTypeRepository.kt", l = {R.styleable.AppCompatTheme_searchViewStyle, 102}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f63090b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f63092d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f63093e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ List<CardBrand> f63094f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f63095g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f63096h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, String str2, List<CardBrand> list, String str3, String str4, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f63092d = str;
            this.f63093e = str2;
            this.f63094f = list;
            this.f63095g = str3;
            this.f63096h = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = b.this.new c(this.f63092d, this.f63093e, this.f63094f, this.f63095g, this.f63096h, continuation);
            cVar.f63090b = obj;
            return cVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x009b, code lost:
        
            if (r1.j(r15, r14) == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r14.f63089a
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L21
                if (r1 == r2) goto L1c
                if (r1 != r3) goto L14
                l30.v.b(r15)
                r13 = r14
                goto L9e
            L14:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r15.<init>(r0)
                throw r15
            L1c:
                l30.v.b(r15)
                r13 = r14
                goto L8b
            L21:
                l30.v.b(r15)
                java.lang.Object r15 = r14.f63090b
                f70.o0 r15 = (f70.o0) r15
                sf.a r1 = sf.a.DEBUG
                sf.b$a r4 = sf.b.INSTANCE
                sf.b r5 = r4.a()
                boolean r5 = r5.b(r1)
                if (r5 == 0) goto L75
                java.lang.Class r15 = r15.getClass()
                java.lang.String r15 = r15.getName()
                kotlin.jvm.internal.s.f(r15)
                r5 = 36
                r6 = 0
                java.lang.String r5 = x60.r.g1(r15, r5, r6, r3, r6)
                r7 = 46
                java.lang.String r5 = x60.r.c1(r5, r7, r6, r3, r6)
                int r7 = r5.length()
                if (r7 != 0) goto L55
                goto L5b
            L55:
                java.lang.String r15 = "Kt"
                java.lang.String r15 = x60.r.I0(r5, r15)
            L5b:
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r7 = "CO."
                r5.append(r7)
                r5.append(r15)
                java.lang.String r15 = r5.toString()
                sf.b r4 = r4.a()
                java.lang.String r5 = "Emitting new detectedCardTypes"
                r4.a(r1, r15, r5, r6)
            L75:
                qe.b r7 = qe.b.this
                java.lang.String r8 = r14.f63092d
                java.lang.String r9 = r14.f63093e
                java.util.List<sf.c> r10 = r14.f63094f
                java.lang.String r11 = r14.f63095g
                java.lang.String r12 = r14.f63096h
                r14.f63089a = r2
                r13 = r14
                java.lang.Object r15 = qe.b.c(r7, r8, r9, r10, r11, r12, r13)
                if (r15 != r0) goto L8b
                goto L9d
            L8b:
                java.util.List r15 = (java.util.List) r15
                if (r15 == 0) goto L9e
                qe.b r1 = qe.b.this
                h70.g r1 = qe.b.d(r1)
                r13.f63089a = r3
                java.lang.Object r15 = r1.j(r15, r14)
                if (r15 != r0) goto L9e
            L9d:
                return r0
            L9e:
                l30.j0 r15 = l30.j0.f45804a
                return r15
            */
            throw new UnsupportedOperationException("Method not decompiled: qe.b.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: DefaultDetectCardTypeRepository.kt */
    @f(c = "com.adyen.checkout.card.internal.data.api.DefaultDetectCardTypeRepository", f = "DefaultDetectCardTypeRepository.kt", l = {179}, m = "makeBinLookup")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f63097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f63098b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f63100d;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f63098b = obj;
            this.f63100d |= Integer.MIN_VALUE;
            return b.this.l(null, null, null, null, null, this);
        }
    }

    public b(bg.b cardEncryptor, a binLookupService) {
        s.i(cardEncryptor, "cardEncryptor");
        s.i(binLookupService, "binLookupService");
        this.cardEncryptor = cardEncryptor;
        this.binLookupService = binLookupService;
        g<List<DetectedCardType>> gVarA = pf.c.a();
        this._detectedCardTypesFlow = gVarA;
        this.detectedCardTypesFlow = i.S(gVarA);
        this.cachedBinLookup = new HashMap<>();
    }

    private final List<DetectedCardType> f(String cardNumber, List<CardBrand> supportedCardBrands) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = b.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "detectCardLocally", null);
        }
        if (cardNumber.length() == 0) {
            return u.n();
        }
        List<CardBrand> listA = CardBrand.INSTANCE.a(cardNumber);
        ArrayList arrayList = new ArrayList(u.y(listA, 10));
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(k((CardBrand) it.next(), supportedCardBrands));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.String r9, java.lang.String r10, java.util.List<sf.CardBrand> r11, java.lang.String r12, java.lang.String r13, kotlin.coroutines.Continuation<? super java.util.List<com.adyen.checkout.card.internal.data.model.DetectedCardType>> r14) {
        /*
            r8 = this;
            boolean r0 = r14 instanceof qe.b.C0979b
            if (r0 == 0) goto L14
            r0 = r14
            qe.b$b r0 = (qe.b.C0979b) r0
            int r1 = r0.f63088e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f63088e = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            qe.b$b r0 = new qe.b$b
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r14 = r7.f63086c
            java.lang.Object r0 = q30.b.f()
            int r1 = r7.f63088e
            r2 = 1
            if (r1 == 0) goto L3b
            if (r1 != r2) goto L33
            java.lang.Object r9 = r7.f63085b
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r7.f63084a
            qe.b r10 = (qe.b) r10
            l30.v.b(r14)
            goto L60
        L33:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3b:
            l30.v.b(r14)
            java.lang.String r14 = r8.j(r9)
            java.util.HashMap<java.lang.String, re.a> r1 = r8.cachedBinLookup
            re.a$b r3 = re.a.b.f65715a
            r1.put(r14, r3)
            r7.f63084a = r8
            r7.f63085b = r14
            r7.f63088e = r2
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            java.lang.Object r9 = r1.l(r2, r3, r4, r5, r6, r7)
            if (r9 != r0) goto L5c
            return r0
        L5c:
            r10 = r14
            r14 = r9
            r9 = r10
            r10 = r8
        L60:
            com.adyen.checkout.card.internal.data.model.BinLookupResponse r14 = (com.adyen.checkout.card.internal.data.model.BinLookupResponse) r14
            if (r14 != 0) goto L6b
            java.util.HashMap<java.lang.String, re.a> r10 = r10.cachedBinLookup
            r10.remove(r9)
            r9 = 0
            return r9
        L6b:
            java.util.List r11 = r10.m(r14)
            java.util.HashMap<java.lang.String, re.a> r10 = r10.cachedBinLookup
            re.a$a r12 = new re.a$a
            r12.<init>(r11)
            r10.put(r9, r12)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.b.g(java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void h(String cardNumber, String publicKey, List<CardBrand> supportedCardBrands, String clientKey, o0 coroutineScope, String type) {
        if (publicKey != null) {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = b.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Launching Bin Lookup", null);
            }
            k.d(coroutineScope, null, null, new c(cardNumber, publicKey, supportedCardBrands, clientKey, type, null), 3, null);
        }
    }

    private final re.a i(String cardNumber) {
        re.a aVar = this.cachedBinLookup.get(j(cardNumber));
        return aVar == null ? a.c.f65716a : aVar;
    }

    private final String j(String cardNumber) {
        return xf.f.f87351a.b(r.r1(cardNumber, 11));
    }

    private final DetectedCardType k(CardBrand cardBrand, List<CardBrand> supportedCardBrands) {
        return new DetectedCardType(cardBrand, false, true, f63078g.contains(cardBrand) ? Brand.d.HIDDEN : Brand.d.REQUIRED, Brand.d.REQUIRED, supportedCardBrands.contains(cardBrand), null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.lang.String r5, java.lang.String r6, java.util.List<sf.CardBrand> r7, java.lang.String r8, java.lang.String r9, kotlin.coroutines.Continuation<? super com.adyen.checkout.card.internal.data.model.BinLookupResponse> r10) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.b.l(java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final List<DetectedCardType> m(BinLookupResponse binLookupResponse) {
        DetectedCardType detectedCardType;
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = b.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "handleBinLookupResponse", null);
        }
        sf.a aVar2 = sf.a.VERBOSE;
        if (companion.a().b(aVar2)) {
            String name2 = b.class.getName();
            s.f(name2);
            String strC12 = r.c1(r.g1(name2, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = r.I0(strC12, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar2, "CO." + name2, "Brands: " + binLookupResponse.getBrands(), null);
        }
        List<Brand> brands = binLookupResponse.getBrands();
        if (brands == null) {
            brands = u.n();
        }
        ArrayList arrayList = new ArrayList();
        for (Brand brand : brands) {
            if (brand.getBrand() == null) {
                detectedCardType = null;
            } else {
                CardBrand cardBrand = new CardBrand(brand.getBrand());
                boolean zE = s.e(brand.getEnableLuhnCheck(), Boolean.TRUE);
                Brand.d.Companion companion2 = Brand.d.INSTANCE;
                String cvcPolicy = brand.getCvcPolicy();
                if (cvcPolicy == null) {
                    cvcPolicy = Brand.d.REQUIRED.getValue();
                }
                Brand.d dVarA = companion2.a(cvcPolicy);
                String expiryDatePolicy = brand.getExpiryDatePolicy();
                if (expiryDatePolicy == null) {
                    expiryDatePolicy = Brand.d.REQUIRED.getValue();
                }
                detectedCardType = new DetectedCardType(cardBrand, true, zE, dVarA, companion2.a(expiryDatePolicy), !s.e(brand.getSupported(), Boolean.FALSE), brand.getPanLength(), brand.getPaymentMethodVariant(), brand.getLocalizedBrand());
            }
            if (detectedCardType != null) {
                arrayList.add(detectedCardType);
            }
        }
        return arrayList;
    }

    private final boolean n(String cardNumber) {
        return cardNumber.length() >= 11;
    }

    @Override // qe.c
    public void a(String cardNumber, String publicKey, List<CardBrand> supportedCardBrands, String clientKey, o0 coroutineScope, String type) {
        s.i(cardNumber, "cardNumber");
        s.i(supportedCardBrands, "supportedCardBrands");
        s.i(clientKey, "clientKey");
        s.i(coroutineScope, "coroutineScope");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = b.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "detectCardType", null);
        }
        if (n(cardNumber)) {
            re.a aVarI = i(cardNumber);
            if (aVarI instanceof a.Available) {
                if (companion.a().b(aVar)) {
                    String name2 = b.class.getName();
                    s.f(name2);
                    String strC12 = r.c1(r.g1(name2, '$', null, 2, null), h.f20778d, null, 2, null);
                    if (strC12.length() != 0) {
                        name2 = r.I0(strC12, "Kt");
                    }
                    companion.a().a(aVar, "CO." + name2, "Retrieving from cache.", null);
                }
                this._detectedCardTypesFlow.a(((a.Available) aVarI).a());
                return;
            }
            if (aVarI instanceof a.b) {
                if (companion.a().b(aVar)) {
                    String name3 = b.class.getName();
                    s.f(name3);
                    String strC13 = r.c1(r.g1(name3, '$', null, 2, null), h.f20778d, null, 2, null);
                    if (strC13.length() != 0) {
                        name3 = r.I0(strC13, "Kt");
                    }
                    companion.a().a(aVar, "CO." + name3, "BinLookup request is in progress.", null);
                }
            } else if (aVarI instanceof a.c) {
                if (companion.a().b(aVar)) {
                    String name4 = b.class.getName();
                    s.f(name4);
                    String strC14 = r.c1(r.g1(name4, '$', null, 2, null), h.f20778d, null, 2, null);
                    if (strC14.length() != 0) {
                        name4 = r.I0(strC14, "Kt");
                    }
                    companion.a().a(aVar, "CO." + name4, "Fetching from network.", null);
                }
                h(cardNumber, publicKey, supportedCardBrands, clientKey, coroutineScope, type);
            }
        }
        this._detectedCardTypesFlow.a(f(cardNumber, supportedCardBrands));
    }

    @Override // qe.c
    public i70.g<List<DetectedCardType>> b() {
        return this.detectedCardTypesFlow;
    }
}
