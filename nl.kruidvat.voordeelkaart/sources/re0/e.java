package re0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.ovolab.asw.consumer2.utils.ListenerHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;
import re0.e;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: StoresManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0002\u000e\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003R$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R6\u0010(\u001a$\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a\u0012\f\u0012\n\u0018\u00010$j\u0004\u0018\u0001`%\u0012\u0004\u0012\u00020\u00040#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lre0/e;", "", "<init>", "()V", "Ll30/j0;", "f", "", "value", "a", "Z", "h", "(Z)V", "isLoading", "Lre0/e$a;", "b", "Lre0/e$a;", "getSearchType", "()Lre0/e$a;", "setSearchType", "(Lre0/e$a;)V", "searchType", "Lcom/ovolab/asw/consumer2/utils/ListenerHandler;", "Lre0/e$b;", "c", "Lcom/ovolab/asw/consumer2/utils/ListenerHandler;", "listenerHandler", "", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "d", "Ljava/util/List;", "getStores", "()Ljava/util/List;", "setStores", "(Ljava/util/List;)V", "stores", "Lkotlin/Function2;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "Lz30/p;", "storesResponseCallback", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a searchType = a.BY_POSITION;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ListenerHandler<b> listenerHandler = new ListenerHandler<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private List<StoreStock> stores = u.n();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p<List<StoreStock>, Exception, j0> storesResponseCallback = new p() { // from class: re0.a
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return e.i(this.f65717a, (List) obj, (Exception) obj2);
        }
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: StoresManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lre0/e$a;", "", "<init>", "(Ljava/lang/String;I)V", "BY_POSITION", "BY_KEYWORD", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a BY_POSITION = new a("BY_POSITION", 0);
        public static final a BY_KEYWORD = new a("BY_KEYWORD", 1);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = r30.b.a(aVarArrA);
        }

        private a(String str, int i11) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{BY_POSITION, BY_KEYWORD};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: StoresManager.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lre0/e$b;", "", "", "loading", "Ll30/j0;", "b", "(Z)V", "", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "stores", "a", "(Ljava/util/List;)V", "", "msg", "onError", "(Ljava/lang/String;)V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface b {
        void a(List<StoreStock> stores);

        void b(boolean loading);

        void onError(String msg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(boolean z11, b it) {
        s.i(it, "it");
        it.b(z11);
        return j0.f45804a;
    }

    private final void f() {
        this.listenerHandler.notify(new l() { // from class: re0.d
            @Override // z30.l
            public final Object invoke(Object obj) {
                return e.g(this.f65720a, (e.b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(e eVar, b it) {
        s.i(it, "it");
        it.a(eVar.stores);
        return j0.f45804a;
    }

    private final void h(final boolean z11) {
        this.isLoading = z11;
        this.listenerHandler.notify(new l() { // from class: re0.c
            @Override // z30.l
            public final Object invoke(Object obj) {
                return e.e(z11, (e.b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(e eVar, List list, final Exception exc) {
        eVar.h(false);
        if (list != null) {
            eVar.stores = list;
            eVar.f();
        }
        if (exc != null) {
            eVar.listenerHandler.notify(new l() { // from class: re0.b
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return e.j(exc, (e.b) obj);
                }
            });
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(Exception exc, b it) {
        s.i(it, "it");
        String localizedMessage = exc.getLocalizedMessage();
        if (localizedMessage != null) {
            it.onError(localizedMessage);
        }
        return j0.f45804a;
    }
}
