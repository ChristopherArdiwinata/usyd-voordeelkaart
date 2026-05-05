package ie0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.page.Component;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import uc0.MyKvUserPersonalOffer;

/* JADX INFO: compiled from: FetchAllOffersUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0004\u0012\u00020\u00050\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ$\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Lie0/v;", "Lie0/c;", "Luc0/e;", "", "Luc0/k1;", "Lie0/v$a;", "Lna0/v;", "offersRepository", "<init>", "(Lna0/v;)V", "params", "a", "(Lie0/v$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lna0/v;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v extends ie0.c<uc0.e<? extends List<? extends MyKvUserPersonalOffer>>, Params> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final na0.v offersRepository;

    /* JADX INFO: renamed from: ie0.v$a, reason: from toString */
    /* JADX INFO: compiled from: FetchAllOffersUseCase.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, d2 = {"Lie0/v$a;", "", "", "currentComponentId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Params {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String currentComponentId;

        public Params(String currentComponentId) {
            kotlin.jvm.internal.s.i(currentComponentId, "currentComponentId");
            this.currentComponentId = currentComponentId;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCurrentComponentId() {
            return this.currentComponentId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Params) && kotlin.jvm.internal.s.e(this.currentComponentId, ((Params) other).currentComponentId);
        }

        public int hashCode() {
            return this.currentComponentId.hashCode();
        }

        public String toString() {
            return "Params(currentComponentId=" + this.currentComponentId + ")";
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f38341a;

        public b(Map map) {
            this.f38341a = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            Component component = (Component) t11;
            Map map = this.f38341a;
            String uid = component != null ? component.getUid() : null;
            if (uid == null) {
                uid = "";
            }
            Integer num = (Integer) map.get(uid);
            Component component2 = (Component) t12;
            Map map2 = this.f38341a;
            String uid2 = component2 != null ? component2.getUid() : null;
            return o30.a.e(num, (Integer) map2.get(uid2 != null ? uid2 : ""));
        }
    }

    /* JADX INFO: compiled from: FetchAllOffersUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.FetchAllOffersUseCase", f = "FetchAllOffersUseCase.kt", l = {25, 36}, m = "execute", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f38342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f38343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f38344c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f38345d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f38346e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f38347f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f38349h;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f38347f = obj;
            this.f38349h |= Integer.MIN_VALUE;
            return v.this.a(null, this);
        }
    }

    public v(na0.v offersRepository) {
        kotlin.jvm.internal.s.i(offersRepository, "offersRepository");
        this.offersRepository = offersRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x016c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(ie0.v.Params r21, kotlin.coroutines.Continuation<? super uc0.e<? extends java.util.List<uc0.MyKvUserPersonalOffer>>> r22) {
        /*
            Method dump skipped, instruction units count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.v.a(ie0.v$a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
