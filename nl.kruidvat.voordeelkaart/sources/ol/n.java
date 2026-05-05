package ol;

import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.ui.core.internal.data.model.AddressItem;
import com.adyen.threeds2.R;
import df.LookupAddress;
import df.f;
import f70.o0;
import i70.r0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import l30.j0;
import of.AddressInputModel;
import pl.AddressListItem;
import pl.AddressLookupInputData;
import pl.AddressOutputData;
import pl.c;
import pl.e;
import pl.g;
import ql.LookupOption;
import sf.b;

/* JADX INFO: compiled from: DefaultAddressLookupDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u001d\u0010\u001e\u001a\u00020\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J#\u0010*\u001a\u00020\r2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\rH\u0016¢\u0006\u0004\b,\u0010\u001aJ\u0017\u0010-\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b/\u0010.J\u0017\u00100\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b0\u0010.J\u0017\u00102\u001a\u00020\r2\u0006\u00101\u001a\u00020\u0010H\u0002¢\u0006\u0004\b2\u0010\u0013J\u0017\u00106\u001a\u0002052\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u0002052\u0006\u00104\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u0002052\u0006\u00104\u001a\u00020;H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u000205H\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u000205H\u0002¢\u0006\u0004\b@\u0010?J\u0017\u0010B\u001a\u0002052\u0006\u00104\u001a\u00020AH\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u0002052\u0006\u00104\u001a\u00020DH\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u000205H\u0002¢\u0006\u0004\bG\u0010?J\u000f\u0010H\u001a\u000205H\u0002¢\u0006\u0004\bH\u0010?J+\u0010M\u001a\u00020L2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\u001c2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020I0\u001cH\u0002¢\u0006\u0004\bM\u0010NJ/\u0010O\u001a\u00020\r2\u000e\b\u0002\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\u001c2\u000e\b\u0002\u0010K\u001a\b\u0012\u0004\u0012\u00020I0\u001cH\u0002¢\u0006\u0004\bO\u0010PR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010[\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R&\u0010h\u001a\b\u0012\u0004\u0012\u0002050b8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bc\u0010d\u0012\u0004\bg\u0010\u001a\u001a\u0004\be\u0010fR \u0010m\u001a\b\u0012\u0004\u0012\u0002050i8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010j\u001a\u0004\bk\u0010lR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u0002030n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u0002030i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010jR\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020L0b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010dR \u0010v\u001a\b\u0012\u0004\u0012\u00020L0i8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bt\u0010j\u001a\u0004\bu\u0010lR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020\u000b0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010pR \u0010z\u001a\b\u0012\u0004\u0012\u00020\u000b0i8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010j\u001a\u0004\by\u0010lR\u001c\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010pR\"\u0010}\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100i8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010j\u001a\u0004\b|\u0010lR\u0015\u0010\u0080\u0001\u001a\u00020L8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b~\u0010\u007fR\u0015\u0010\u0081\u0001\u001a\u0002058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bw\u0010?¨\u0006\u0082\u0001"}, d2 = {"Lol/n;", "Lol/c;", "Lol/a;", "Lnl/a;", "addressRepository", "Ljava/util/Locale;", "shopperLocale", "<init>", "(Lnl/a;Ljava/util/Locale;)V", "Lf70/o0;", "coroutineScope", "Lof/a;", "addressInputModel", "Ll30/j0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Lf70/o0;Lof/a;)V", "", "query", "A", "(Ljava/lang/String;)V", "Ldf/n;", "lookupAddress", "", "h", "(Ldf/n;)Z", "Y", "()V", m20.a.f49005b, "", "options", "v", "(Ljava/util/List;)V", "Ldf/f;", "addressLookupResult", "u", "(Ldf/f;)V", "Ldf/e;", "addressLookupCallback", "n", "(Ldf/e;)V", "Lkotlin/Function1;", "update", "y", "(Lz30/l;)V", "clear", "N", "(Lf70/o0;)V", "I", "O", "countryCode", "K", "Lpl/c;", "event", "Lpl/e;", m20.a.f49006c, "(Lpl/c;)Lpl/e;", "Lpl/c$c;", "r", "(Lpl/c$c;)Lpl/e;", "Lpl/c$g;", "z", "(Lpl/c$g;)Lpl/e;", "p", "()Lpl/e;", "w", "Lpl/c$h;", "C", "(Lpl/c$h;)Lpl/e;", "Lpl/c$f;", "x", "(Lpl/c$f;)Lpl/e;", "s", "q", "Lpl/b;", "countryOptions", "stateOptions", "Lpl/f;", "j", "(Ljava/util/List;Ljava/util/List;)Lpl/f;", "k", "(Ljava/util/List;Ljava/util/List;)V", "a", "Lnl/a;", "b", "Ljava/util/Locale;", "c", "Lf70/o0;", "d", "Lol/a;", "B", "()Lol/a;", "addressDelegate", "e", "Ldf/e;", "Lpl/d;", "f", "Lpl/d;", "addressLookupInputData", "Li70/b0;", "g", "Li70/b0;", "o", "()Li70/b0;", "getMutableAddressLookupStateFlow$ui_core_release$annotations", "mutableAddressLookupStateFlow", "Li70/g;", "Li70/g;", "W", "()Li70/g;", "addressLookupStateFlow", "Lh70/g;", "i", "Lh70/g;", "addressLookupEventChannel", "addressLookupEventFlow", "_addressOutputDataFlow", "l", "b0", "addressOutputDataFlow", "m", "submitAddressChannel", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "addressLookupSubmitFlow", "addressLookupErrorPopupChannel", "E", "addressLookupErrorPopupFlow", "J", "()Lpl/f;", "addressOutputData", "currentAddressLookupState", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n implements ol.c, ol.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final nl.a addressRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Locale shopperLocale;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private o0 coroutineScope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ol.a addressDelegate;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private df.e addressLookupCallback;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final AddressLookupInputData addressLookupInputData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<pl.e> mutableAddressLookupStateFlow;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final i70.g<pl.e> addressLookupStateFlow;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final h70.g<pl.c> addressLookupEventChannel;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final i70.g<pl.c> addressLookupEventFlow;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<AddressOutputData> _addressOutputDataFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final i70.g<AddressOutputData> addressOutputDataFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final h70.g<AddressInputModel> submitAddressChannel;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final i70.g<AddressInputModel> addressLookupSubmitFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final h70.g<String> addressLookupErrorPopupChannel;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final i70.g<String> addressLookupErrorPopupFlow;

    /* JADX INFO: compiled from: DefaultAddressLookupDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.ui.DefaultAddressLookupDelegate$initialize$1", f = "DefaultAddressLookupDelegate.kt", l = {R.styleable.AppCompatTheme_radioButtonStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lpl/c;", "addressLookupEvent", "Ll30/j0;", "<anonymous>", "(Lpl/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<pl.c, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f58196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f58197b;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(pl.c cVar, Continuation<? super j0> continuation) {
            return ((a) create(cVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = n.this.new a(continuation);
            aVar.f58197b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            pl.c cVar;
            Object objF = q30.b.f();
            int i11 = this.f58196a;
            if (i11 == 0) {
                l30.v.b(obj);
                pl.c cVar2 = (pl.c) this.f58197b;
                i70.b0<pl.e> b0VarO = n.this.o();
                pl.e eVarD = n.this.D(cVar2);
                this.f58197b = cVar2;
                this.f58196a = 1;
                if (b0VarO.emit(eVarD, this) == objF) {
                    return objF;
                }
                cVar = cVar2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cVar = (pl.c) this.f58197b;
                l30.v.b(obj);
            }
            if (cVar instanceof c.ErrorResult) {
                n.this.addressLookupErrorPopupChannel.a(((c.ErrorResult) cVar).getMessage());
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultAddressLookupDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.ui.DefaultAddressLookupDelegate$subscribeToCountryList$1", f = "DefaultAddressLookupDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/adyen/checkout/ui/core/internal/data/model/AddressItem;", "it", "Ll30/j0;", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<List<? extends AddressItem>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f58199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f58200b;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<AddressItem> list, Continuation<? super j0> continuation) {
            return ((b) create(list, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = n.this.new b(continuation);
            bVar.f58200b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f58199a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            List<AddressItem> list = (List) this.f58200b;
            n nVar = n.this;
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = nVar.getClass().getName();
                kotlin.jvm.internal.s.f(name);
                String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = x60.r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "country flow", null);
            }
            rl.a aVar2 = rl.a.f65948a;
            List<AddressListItem> listB = aVar2.b(n.this.shopperLocale, new g.b(), list);
            n nVar2 = n.this;
            n.l(nVar2, aVar2.h(listB, nVar2.addressLookupInputData.getSelectedAddress().getCountry()), null, 2, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultAddressLookupDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.ui.DefaultAddressLookupDelegate$subscribeToStateList$1", f = "DefaultAddressLookupDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/adyen/checkout/ui/core/internal/data/model/AddressItem;", "it", "Ll30/j0;", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<List<? extends AddressItem>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f58202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f58203b;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<AddressItem> list, Continuation<? super j0> continuation) {
            return ((c) create(list, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = n.this.new c(continuation);
            cVar.f58203b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f58202a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            List<AddressItem> list = (List) this.f58203b;
            n nVar = n.this;
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = nVar.getClass().getName();
                kotlin.jvm.internal.s.f(name);
                String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = x60.r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar, "CO." + name, "state flow " + list, null);
            }
            rl.a aVar2 = rl.a.f65948a;
            List<AddressListItem> listC = aVar2.c(list);
            n nVar2 = n.this;
            nVar2.k(aVar2.h(nVar2.J().e(), n.this.addressLookupInputData.getSelectedAddress().getCountry()), aVar2.h(listC, n.this.addressLookupInputData.getSelectedAddress().getStateOrProvince()));
            return j0.f45804a;
        }
    }

    public n(nl.a addressRepository, Locale shopperLocale) {
        kotlin.jvm.internal.s.i(addressRepository, "addressRepository");
        kotlin.jvm.internal.s.i(shopperLocale, "shopperLocale");
        this.addressRepository = addressRepository;
        this.shopperLocale = shopperLocale;
        this.addressDelegate = this;
        AddressLookupInputData addressLookupInputData = new AddressLookupInputData(null, null, 3, null);
        this.addressLookupInputData = addressLookupInputData;
        i70.b0<pl.e> b0VarA = r0.a(e.c.f61607a);
        this.mutableAddressLookupStateFlow = b0VarA;
        this.addressLookupStateFlow = b0VarA;
        h70.g<pl.c> gVarA = pf.c.a();
        this.addressLookupEventChannel = gVarA;
        this.addressLookupEventFlow = i70.i.S(gVarA);
        i70.b0<AddressOutputData> b0VarA2 = r0.a(rl.b.f65950a.c(addressLookupInputData.getSelectedAddress(), ol.b.LOOKUP, kotlin.collections.u.n(), kotlin.collections.u.n(), false));
        this._addressOutputDataFlow = b0VarA2;
        this.addressOutputDataFlow = b0VarA2;
        h70.g<AddressInputModel> gVarA2 = pf.c.a();
        this.submitAddressChannel = gVarA2;
        this.addressLookupSubmitFlow = i70.i.S(gVarA2);
        h70.g<String> gVarA3 = pf.c.a();
        this.addressLookupErrorPopupChannel = gVarA3;
        this.addressLookupErrorPopupFlow = i70.i.S(gVarA3);
    }

    private final pl.e C(c.SearchResult event) {
        if (!(m() instanceof e.C0954e)) {
            return m();
        }
        if (event.a().isEmpty()) {
            return new e.Error(this.addressLookupInputData.getQuery());
        }
        String query = this.addressLookupInputData.getQuery();
        List<LookupAddress> listA = event.a();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listA, 10));
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(new LookupOption((LookupAddress) it.next(), false));
        }
        return new e.SearchResult(query, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final pl.e D(pl.c event) {
        if (event instanceof c.Initialize) {
            return r((c.Initialize) event);
        }
        if (event instanceof c.Query) {
            return z((c.Query) event);
        }
        if (kotlin.jvm.internal.s.e(event, c.a.f61594a)) {
            return p();
        }
        if (kotlin.jvm.internal.s.e(event, c.e.f61598a)) {
            return w();
        }
        if (event instanceof c.SearchResult) {
            return C((c.SearchResult) event);
        }
        if (event instanceof c.OptionSelected) {
            return x((c.OptionSelected) event);
        }
        if (event instanceof c.d) {
            return s();
        }
        if (event instanceof c.ErrorResult) {
            return q();
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void I(o0 coroutineScope) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = n.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "requesting countries", null);
        }
        this.addressRepository.a(this.shopperLocale, coroutineScope);
    }

    private final void K(String countryCode) {
        j0 j0Var;
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = n.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "requesting states for " + countryCode, null);
        }
        o0 o0Var = this.coroutineScope;
        if (o0Var != null) {
            this.addressRepository.d(this.shopperLocale, countryCode, o0Var);
            j0Var = j0.f45804a;
        } else {
            j0Var = null;
        }
        if (j0Var == null) {
            throw new CheckoutException("Coroutine scope hasn't been initalized.", null, 2, null);
        }
    }

    private final void N(o0 coroutineScope) {
        i70.i.K(i70.i.P(this.addressRepository.b(), new b(null)), coroutineScope);
    }

    private final void O(o0 coroutineScope) {
        i70.i.K(i70.i.P(this.addressRepository.c(), new c(null)), coroutineScope);
    }

    private final AddressOutputData j(List<AddressListItem> countryOptions, List<AddressListItem> stateOptions) {
        return rl.b.f65950a.c(this.addressLookupInputData.getSelectedAddress(), ol.b.LOOKUP, countryOptions, stateOptions, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(List<AddressListItem> countryOptions, List<AddressListItem> stateOptions) {
        this._addressOutputDataFlow.a(j(countryOptions, stateOptions));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void l(n nVar, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = nVar.J().e();
        }
        if ((i11 & 2) != 0) {
            list2 = nVar.J().h();
        }
        nVar.k(list, list2);
    }

    private final pl.e m() {
        return this.mutableAddressLookupStateFlow.getValue();
    }

    private final pl.e p() {
        return !this.addressLookupInputData.getSelectedAddress().i() ? new e.Form(this.addressLookupInputData.getSelectedAddress()) : e.c.f61607a;
    }

    private final pl.e q() {
        List<LookupOption> listA;
        if (!(m() instanceof e.SearchResult)) {
            return m();
        }
        pl.e eVarM = m();
        List listN = null;
        e.SearchResult searchResult = eVarM instanceof e.SearchResult ? (e.SearchResult) eVarM : null;
        String query = searchResult != null ? searchResult.getQuery() : null;
        if (query == null) {
            query = "";
        }
        pl.e eVarM2 = m();
        e.SearchResult searchResult2 = eVarM2 instanceof e.SearchResult ? (e.SearchResult) eVarM2 : null;
        if (searchResult2 != null && (listA = searchResult2.a()) != null) {
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listA, 10));
            Iterator<T> it = listA.iterator();
            while (it.hasNext()) {
                arrayList.add(LookupOption.b((LookupOption) it.next(), null, false, 1, null));
            }
            listN = arrayList;
        }
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        return new e.SearchResult(query, listN);
    }

    private final pl.e r(c.Initialize event) {
        this.addressLookupInputData.getSelectedAddress().l(event.getAddress());
        return event.getAddress().i() ? e.c.f61607a : new e.Form(event.getAddress());
    }

    private final pl.e s() {
        return m() instanceof e.Form ? e.d.f61608a : m();
    }

    private final pl.e w() {
        return ((m() instanceof e.c) || (m() instanceof e.Error) || (m() instanceof e.SearchResult)) ? new e.Form(null) : m();
    }

    private final pl.e x(c.OptionSelected event) {
        if (!(m() instanceof e.SearchResult)) {
            return m();
        }
        if (!event.getLoading()) {
            event.getLookupAddress().a();
            return new e.Form(df.d.a(null));
        }
        pl.e eVarM = m();
        kotlin.jvm.internal.s.g(eVarM, "null cannot be cast to non-null type com.adyen.checkout.ui.core.internal.ui.model.AddressLookupState.SearchResult");
        String query = ((e.SearchResult) eVarM).getQuery();
        pl.e eVarM2 = m();
        kotlin.jvm.internal.s.g(eVarM2, "null cannot be cast to non-null type com.adyen.checkout.ui.core.internal.ui.model.AddressLookupState.SearchResult");
        List<LookupOption> listA = ((e.SearchResult) eVarM2).a();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listA, 10));
        for (LookupOption lookupOption : listA) {
            arrayList.add(new LookupOption(lookupOption.getLookupAddress(), kotlin.jvm.internal.s.e(lookupOption.getLookupAddress(), event.getLookupAddress())));
        }
        return new e.SearchResult(query, arrayList);
    }

    private final pl.e z(c.Query event) {
        this.addressLookupInputData.c(event.getQuery());
        return e.C0954e.f61609a;
    }

    @Override // ol.c
    public void A(String query) {
        kotlin.jvm.internal.s.i(query, "query");
        if (query.length() == 0) {
            this.addressLookupEventChannel.a(c.a.f61594a);
        } else {
            this.addressLookupEventChannel.a(new c.Query(query));
        }
        df.e eVar = this.addressLookupCallback;
        if (eVar != null) {
            eVar.i(query);
        }
    }

    @Override // ol.c
    /* JADX INFO: renamed from: B, reason: from getter */
    public ol.a getAddressDelegate() {
        return this.addressDelegate;
    }

    @Override // ol.c
    public i70.g<String> E() {
        return this.addressLookupErrorPopupFlow;
    }

    @Override // ol.c
    public i70.g<AddressInputModel> H() {
        return this.addressLookupSubmitFlow;
    }

    @Override // ol.a
    public AddressOutputData J() {
        return this._addressOutputDataFlow.getValue();
    }

    @Override // ol.c
    public void L(o0 coroutineScope, AddressInputModel addressInputModel) {
        kotlin.jvm.internal.s.i(coroutineScope, "coroutineScope");
        kotlin.jvm.internal.s.i(addressInputModel, "addressInputModel");
        this.coroutineScope = coroutineScope;
        i70.i.K(i70.i.P(this.addressLookupEventFlow, new a(null)), coroutineScope);
        N(coroutineScope);
        O(coroutineScope);
        I(coroutineScope);
        this.addressLookupEventChannel.a(new c.Initialize(addressInputModel));
    }

    @Override // ol.c
    public void S() {
        if (getAddressDelegate().J().l()) {
            this.submitAddressChannel.a(this.addressLookupInputData.getSelectedAddress());
        } else {
            this.addressLookupEventChannel.a(c.d.f61597a);
        }
    }

    @Override // ol.c
    public i70.g<pl.e> W() {
        return this.addressLookupStateFlow;
    }

    @Override // ol.c
    public void Y() {
        this.addressLookupEventChannel.a(c.e.f61598a);
    }

    @Override // ol.a
    public i70.g<AddressOutputData> b0() {
        return this.addressOutputDataFlow;
    }

    @Override // ol.c
    public void clear() {
        this.coroutineScope = null;
    }

    @Override // ol.c
    public boolean h(LookupAddress lookupAddress) {
        kotlin.jvm.internal.s.i(lookupAddress, "lookupAddress");
        df.e eVar = this.addressLookupCallback;
        boolean zD = eVar != null ? eVar.d(lookupAddress) : false;
        this.addressLookupEventChannel.a(new c.OptionSelected(lookupAddress, zD));
        return zD;
    }

    @Override // ol.c
    public void n(df.e addressLookupCallback) {
        kotlin.jvm.internal.s.i(addressLookupCallback, "addressLookupCallback");
        this.addressLookupCallback = addressLookupCallback;
    }

    public final i70.b0<pl.e> o() {
        return this.mutableAddressLookupStateFlow;
    }

    @Override // ol.c
    public void u(df.f addressLookupResult) {
        kotlin.jvm.internal.s.i(addressLookupResult, "addressLookupResult");
        if (addressLookupResult instanceof f.b) {
            this.addressLookupEventChannel.a(new c.ErrorResult(((f.b) addressLookupResult).a()));
        } else if (addressLookupResult instanceof f.Completed) {
            this.addressLookupEventChannel.a(new c.OptionSelected(((f.Completed) addressLookupResult).getLookupAddress(), false));
        }
    }

    @Override // ol.c
    public void v(List<LookupAddress> options) {
        kotlin.jvm.internal.s.i(options, "options");
        this.addressLookupEventChannel.a(new c.SearchResult(options));
    }

    @Override // ol.a
    public void y(z30.l<? super AddressInputModel, j0> update) {
        kotlin.jvm.internal.s.i(update, "update");
        update.invoke(this.addressLookupInputData.getSelectedAddress());
        K(this.addressLookupInputData.getSelectedAddress().getCountry());
        l(this, null, null, 3, null);
    }
}
