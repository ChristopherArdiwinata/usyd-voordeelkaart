package k9;

import com.adyen.threeds2.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC1830h;
import kotlin.AbstractC1895y1;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.collections.u;

/* JADX INFO: compiled from: RouteEncoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0005\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B1\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00100\u00062\u0006\u0010\f\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u00020\r\"\u0004\b\u0001\u0010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00132\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001d\u0010\u000fJ\u000f\u0010\u001e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R(\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010+\u001a\u00020'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b%\u0010*R&\u0010.\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00100,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010&R\u0016\u00100\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010\u001d¨\u00061"}, d2 = {"Lk9/l;", "", "T", "Lv70/b;", "Ls70/b;", "serializer", "", "", "Le9/y1;", "typeMap", "<init>", "(Ls70/b;Ljava/util/Map;)V", "value", "Ll30/j0;", "K", "(Ljava/lang/Object;)V", "", "J", "(Ljava/lang/Object;)Ljava/util/Map;", "Ls70/i;", "l", "(Ls70/i;Ljava/lang/Object;)V", "Lu70/f;", "descriptor", "", "index", "", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Lu70/f;I)Z", "I", "t", "()V", "Lv70/f;", "C", "(Lu70/f;)Lv70/f;", "a", "Ls70/b;", "b", "Ljava/util/Map;", "Lz70/c;", "c", "Lz70/c;", "()Lz70/c;", "serializersModule", "", "d", "map", "e", "elementIndex", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l<T> extends v70.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s70.b<T> serializer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Map<String, AbstractC1895y1<Object>> typeMap;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final z70.c serializersModule;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Map<String, List<String>> map;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int elementIndex;

    /* JADX WARN: Multi-variable type inference failed */
    public l(s70.b<T> serializer, Map<String, ? extends AbstractC1895y1<Object>> typeMap) {
        kotlin.jvm.internal.s.i(serializer, "serializer");
        kotlin.jvm.internal.s.i(typeMap, "typeMap");
        this.serializer = serializer;
        this.typeMap = typeMap;
        this.serializersModule = z70.d.a();
        this.map = new LinkedHashMap();
        this.elementIndex = -1;
    }

    private final void K(Object value) {
        String strE = this.serializer.getDescriptor().e(this.elementIndex);
        AbstractC1895y1<Object> abstractC1895y1 = this.typeMap.get(strE);
        if (abstractC1895y1 != null) {
            this.map.put(strE, abstractC1895y1 instanceof AbstractC1830h ? ((AbstractC1830h) abstractC1895y1).l(value) : u.e(abstractC1895y1.i(value)));
            return;
        }
        throw new IllegalStateException(("Cannot find NavType for argument " + strE + ". Please provide NavType through typeMap.").toString());
    }

    @Override // v70.b, v70.f
    public v70.f C(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        if (r.t(descriptor)) {
            this.elementIndex = 0;
        }
        return super.C(descriptor);
    }

    @Override // v70.b
    public boolean H(u70.f descriptor, int index) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        this.elementIndex = index;
        return true;
    }

    @Override // v70.b
    public void I(Object value) {
        kotlin.jvm.internal.s.i(value, "value");
        K(value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, List<String>> J(Object value) {
        kotlin.jvm.internal.s.i(value, "value");
        super.l(this.serializer, value);
        return r0.u(this.map);
    }

    @Override // v70.f
    /* JADX INFO: renamed from: b, reason: from getter */
    public z70.c getSerializersModule() {
        return this.serializersModule;
    }

    @Override // v70.b, v70.f
    public <T> void l(s70.i<? super T> serializer, T value) {
        kotlin.jvm.internal.s.i(serializer, "serializer");
        K(value);
    }

    @Override // v70.f
    public void t() {
        K(null);
    }
}
