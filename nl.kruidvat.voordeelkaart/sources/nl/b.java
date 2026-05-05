package nl;

import com.adyen.checkout.core.internal.data.model.b;
import com.adyen.checkout.ui.core.internal.data.model.AddressItem;
import com.adyen.threeds2.R;
import f70.i;
import f70.k0;
import f70.o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import sf.e;
import z30.p;

/* JADX INFO: compiled from: AddressService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\f\u0010\rJ&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013¨\u0006\u0014"}, d2 = {"Lnl/b;", "", "Ltf/b;", "httpClient", "Lf70/k0;", "coroutineDispatcher", "<init>", "(Ltf/b;Lf70/k0;)V", "", "shopperLocale", "", "Lcom/adyen/checkout/ui/core/internal/data/model/AddressItem;", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countryCode", "c", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ltf/b;", "Lf70/k0;", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final tf.b httpClient;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k0 coroutineDispatcher;

    /* JADX INFO: compiled from: AddressService.kt */
    @f(c = "com.adyen.checkout.ui.core.internal.data.api.AddressService$getCountries$2", f = "AddressService.kt", l = {27}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf70/o0;", "", "Lcom/adyen/checkout/ui/core/internal/data/model/AddressItem;", "<anonymous>", "(Lf70/o0;)Ljava/util/List;"}, k = 3, mv = {1, 9, 0})
    static final class a extends m implements p<o0, Continuation<? super List<? extends AddressItem>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52810a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f52812c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f52812c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new a(this.f52812c, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(o0 o0Var, Continuation<? super List<AddressItem>> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f52810a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            tf.b bVar = b.this.httpClient;
            String str = "datasets/countries/" + this.f52812c + ".json";
            b.a<AddressItem> aVar = AddressItem.SERIALIZER;
            this.f52810a = 1;
            Object objD = tf.c.d(bVar, str, aVar, null, this, 4, null);
            return objD == objF ? objF : objD;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(o0 o0Var, Continuation<? super List<? extends AddressItem>> continuation) {
            return invoke2(o0Var, (Continuation<? super List<AddressItem>>) continuation);
        }
    }

    /* JADX INFO: renamed from: nl.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AddressService.kt */
    @f(c = "com.adyen.checkout.ui.core.internal.data.api.AddressService$getStates$2", f = "AddressService.kt", l = {37}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf70/o0;", "", "Lcom/adyen/checkout/ui/core/internal/data/model/AddressItem;", "<anonymous>", "(Lf70/o0;)Ljava/util/List;"}, k = 3, mv = {1, 9, 0})
    static final class C0817b extends m implements p<o0, Continuation<? super List<? extends AddressItem>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52813a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f52815c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f52816d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0817b(String str, String str2, Continuation<? super C0817b> continuation) {
            super(2, continuation);
            this.f52815c = str;
            this.f52816d = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new C0817b(this.f52815c, this.f52816d, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(o0 o0Var, Continuation<? super List<AddressItem>> continuation) {
            return ((C0817b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f52813a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            tf.b bVar = b.this.httpClient;
            String str = "datasets/states/" + this.f52815c + "/" + this.f52816d + ".json";
            b.a<AddressItem> aVar = AddressItem.SERIALIZER;
            this.f52813a = 1;
            Object objD = tf.c.d(bVar, str, aVar, null, this, 4, null);
            return objD == objF ? objF : objD;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(o0 o0Var, Continuation<? super List<? extends AddressItem>> continuation) {
            return invoke2(o0Var, (Continuation<? super List<AddressItem>>) continuation);
        }
    }

    public b(tf.b httpClient, k0 coroutineDispatcher) {
        s.i(httpClient, "httpClient");
        s.i(coroutineDispatcher, "coroutineDispatcher");
        this.httpClient = httpClient;
        this.coroutineDispatcher = coroutineDispatcher;
    }

    public final Object b(String str, Continuation<? super List<AddressItem>> continuation) {
        return i.g(this.coroutineDispatcher, new a(str, null), continuation);
    }

    public final Object c(String str, String str2, Continuation<? super List<AddressItem>> continuation) {
        return i.g(this.coroutineDispatcher, new C0817b(str2, str, null), continuation);
    }

    public /* synthetic */ b(tf.b bVar, k0 k0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i11 & 2) != 0 ? e.f69090a.b() : k0Var);
    }
}
