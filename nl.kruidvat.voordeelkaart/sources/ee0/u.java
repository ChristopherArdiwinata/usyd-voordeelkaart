package ee0;

import com.adyen.threeds2.R;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: IndexedLazyColumn.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\u000e\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ]\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00070\n2\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001a¨\u0006\u001c"}, d2 = {"Lee0/u;", "Lv2/r0;", "lazyListScope", "Lee0/v;", "state", "<init>", "(Lv2/r0;Lee0/v;)V", "", "key", "contentType", "Lkotlin/Function1;", "Lv2/f;", "Ll30/j0;", "content", "d", "(Ljava/lang/Object;Ljava/lang/Object;Lz30/q;)V", "", "count", "Lkotlin/Function2;", "itemContent", "c", "(ILz30/l;Lz30/l;Lz30/r;)V", "a", "Lv2/r0;", "b", "Lee0/v;", "I", "currentItemLayoutIndex", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u implements v2.r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v2.r0 lazyListScope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final v state;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int currentItemLayoutIndex;

    public u(v2.r0 lazyListScope, v state) {
        kotlin.jvm.internal.s.i(lazyListScope, "lazyListScope");
        kotlin.jvm.internal.s.i(state, "state");
        this.lazyListScope = lazyListScope;
        this.state = state;
    }

    @Override // v2.r0
    public void c(int count, z30.l<? super Integer, ? extends Object> key, z30.l<? super Integer, ? extends Object> contentType, z30.r<? super v2.f, ? super Integer, ? super InterfaceC3901q, ? super Integer, l30.j0> itemContent) {
        kotlin.jvm.internal.s.i(contentType, "contentType");
        kotlin.jvm.internal.s.i(itemContent, "itemContent");
        this.lazyListScope.c(count, key, contentType, itemContent);
        for (int i11 = 0; i11 < count; i11++) {
            Object objInvoke = key != null ? key.invoke(Integer.valueOf(i11)) : null;
            if (objInvoke != null) {
                this.state.c(objInvoke, this.currentItemLayoutIndex);
            }
            this.currentItemLayoutIndex++;
        }
    }

    @Override // v2.r0
    public void d(Object key, Object contentType, z30.q<? super v2.f, ? super InterfaceC3901q, ? super Integer, l30.j0> content) {
        kotlin.jvm.internal.s.i(content, "content");
        this.lazyListScope.d(key, contentType, content);
        if (key != null) {
            this.state.c(key, this.currentItemLayoutIndex);
        }
        this.currentItemLayoutIndex++;
    }

    @Override // v2.r0
    public /* bridge */ void j(Object obj, Object obj2, z30.r<? super v2.f, ? super Integer, ? super InterfaceC3901q, ? super Integer, l30.j0> rVar) {
        super.j(obj, obj2, rVar);
    }
}
