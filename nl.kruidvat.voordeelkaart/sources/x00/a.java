package x00;

import com.adyen.threeds2.R;
import com.ovolab.taggstar.network.model.TaggstarResult;
import gk0.y;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import y00.c;

/* JADX INFO: compiled from: RemoteDataSource.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\fJ/\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\fJ/\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lx00/a;", "", "Ly00/c;", "taggstarApi", "<init>", "(Ly00/c;)V", "", "", "body", "Lgk0/y;", "Lcom/ovolab/taggstar/network/model/TaggstarResult;", "d", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "a", "c", "Ly00/c;", "taggstar_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c taggstarApi;

    public a(c taggstarApi) {
        s.i(taggstarApi, "taggstarApi");
        this.taggstarApi = taggstarApi;
    }

    public final Object a(Map<String, ? extends Object> map, Continuation<? super y<TaggstarResult>> continuation) {
        return c.a.a(this.taggstarApi, map, null, continuation, 2, null);
    }

    public final Object b(Map<String, ? extends Object> map, Continuation<? super y<TaggstarResult>> continuation) {
        return c.a.b(this.taggstarApi, map, null, false, continuation, 6, null);
    }

    public final Object c(Map<String, ? extends Object> map, Continuation<? super y<TaggstarResult>> continuation) {
        return c.a.c(this.taggstarApi, map, null, continuation, 2, null);
    }

    public final Object d(Map<String, ? extends Object> map, Continuation<? super y<TaggstarResult>> continuation) {
        return c.a.d(this.taggstarApi, map, null, false, continuation, 6, null);
    }
}
