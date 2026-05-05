package y00;

import com.adyen.threeds2.R;
import com.ovolab.taggstar.network.model.TaggstarResult;
import gk0.y;
import java.util.Map;
import jk0.o;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: TaggstarApi.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001JE\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0016\b\u0001\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJE\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0016\b\u0001\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000bJ;\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0016\b\u0001\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0003H§@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0016\b\u0001\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0003H§@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Ly00/c;", "", "", "", "body", "key", "", "detail", "Lgk0/y;", "Lcom/ovolab/taggstar/network/model/TaggstarResult;", "b", "(Ljava/util/Map;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "a", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "taggstar_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface c {

    /* JADX INFO: compiled from: TaggstarApi.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static /* synthetic */ Object a(c cVar, Map map, String str, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: basketVisit");
            }
            if ((i11 & 2) != 0) {
                str = "theperfumeshopcom";
            }
            return cVar.a(map, str, continuation);
        }

        public static /* synthetic */ Object b(c cVar, Map map, String str, boolean z11, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: categoryVisit");
            }
            if ((i11 & 2) != 0) {
                str = "theperfumeshopcom";
            }
            if ((i11 & 4) != 0) {
                z11 = true;
            }
            return cVar.c(map, str, z11, continuation);
        }

        public static /* synthetic */ Object c(c cVar, Map map, String str, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createOrder");
            }
            if ((i11 & 2) != 0) {
                str = "theperfumeshopcom";
            }
            return cVar.d(map, str, continuation);
        }

        public static /* synthetic */ Object d(c cVar, Map map, String str, boolean z11, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: productVisit");
            }
            if ((i11 & 2) != 0) {
                str = "theperfumeshopcom";
            }
            if ((i11 & 4) != 0) {
                z11 = true;
            }
            return cVar.b(map, str, z11, continuation);
        }
    }

    @o("/api/v2/key/{key}/basket/visit")
    Object a(@jk0.a Map<String, Object> map, @s("key") String str, Continuation<? super y<TaggstarResult>> continuation);

    @o("/api/v2/key/{key}/product/visit")
    Object b(@jk0.a Map<String, Object> map, @s("key") String str, @t("detail") boolean z11, Continuation<? super y<TaggstarResult>> continuation);

    @o("/api/v2/key/{key}/category/visit")
    Object c(@jk0.a Map<String, Object> map, @s("key") String str, @t("detail") boolean z11, Continuation<? super y<TaggstarResult>> continuation);

    @o("/api/v2/key/{key}/conversion/order")
    Object d(@jk0.a Map<String, Object> map, @s("key") String str, Continuation<? super y<TaggstarResult>> continuation);
}
