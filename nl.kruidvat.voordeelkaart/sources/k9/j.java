package k9;

import android.os.Bundle;
import com.adyen.threeds2.R;
import java.util.Map;
import kotlin.AbstractC1895y1;
import kotlin.Metadata;

/* JADX INFO: compiled from: RouteDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B-\b\u0016\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010 \u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH\u0000¢\u0006\u0004\b \u0010!J#\u0010\"\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH\u0016¢\u0006\u0004\b\"\u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R \u00103\u001a\u00020-8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b.\u0010/\u0012\u0004\b1\u00102\u001a\u0004\b$\u00100¨\u00064"}, d2 = {"Lk9/j;", "Lv70/a;", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "", "Le9/y1;", "typeMap", "<init>", "(Landroid/os/Bundle;Ljava/util/Map;)V", "", "M", "()Ljava/lang/Object;", "Lu70/f;", "descriptor", "", "C", "(Lu70/f;)I", "K", "", "h", "()Ljava/lang/Void;", "", "E", "()Z", "Lv70/e;", m20.a.f49006c, "(Lu70/f;)Lv70/e;", "T", "Ls70/a;", "deserializer", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Ls70/a;)Ljava/lang/Object;", "u", "Lk9/a;", "b", "Lk9/a;", "store", "c", "I", "elementIndex", "d", "Ljava/lang/String;", "elementName", "Lz70/c;", "e", "Lz70/c;", "()Lz70/c;", "getSerializersModule$annotations", "()V", "serializersModule", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j extends v70.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a store;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int elementIndex;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String elementName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z70.c serializersModule;

    public j(Bundle bundle, Map<String, ? extends AbstractC1895y1<?>> typeMap) {
        kotlin.jvm.internal.s.i(bundle, "bundle");
        kotlin.jvm.internal.s.i(typeMap, "typeMap");
        this.elementIndex = -1;
        this.elementName = "";
        this.serializersModule = z70.e.a();
        this.store = new s(bundle, typeMap);
    }

    private final Object M() {
        Object objB = this.store.b(this.elementName);
        if (objB != null) {
            return objB;
        }
        throw new IllegalStateException(("Unexpected null value for non-nullable argument " + this.elementName).toString());
    }

    @Override // v70.c
    public int C(u70.f descriptor) {
        String strE;
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        int i11 = this.elementIndex;
        do {
            i11++;
            if (i11 >= descriptor.getElementsCount()) {
                return -1;
            }
            strE = descriptor.e(i11);
        } while (!this.store.a(strE));
        this.elementIndex = i11;
        this.elementName = strE;
        return i11;
    }

    @Override // v70.a, v70.e
    public v70.e D(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        if (r.t(descriptor)) {
            this.elementName = descriptor.e(0);
            this.elementIndex = 0;
        }
        return super.D(descriptor);
    }

    @Override // v70.a, v70.e
    public boolean E() {
        return this.store.b(this.elementName) != null;
    }

    @Override // v70.a
    public Object K() {
        return M();
    }

    public final <T> T L(s70.a<? extends T> deserializer) {
        kotlin.jvm.internal.s.i(deserializer, "deserializer");
        return (T) super.u(deserializer);
    }

    @Override // v70.c
    /* JADX INFO: renamed from: b, reason: from getter */
    public z70.c getSerializersModule() {
        return this.serializersModule;
    }

    @Override // v70.a, v70.e
    public Void h() {
        return null;
    }

    @Override // v70.a, v70.e
    public <T> T u(s70.a<? extends T> deserializer) {
        kotlin.jvm.internal.s.i(deserializer, "deserializer");
        return (T) M();
    }
}
