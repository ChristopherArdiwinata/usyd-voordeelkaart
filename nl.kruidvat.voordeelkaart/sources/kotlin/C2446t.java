package kotlin;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.InterfaceC2452u1;
import kotlin.Metadata;
import kotlin.collections.n;

/* JADX INFO: renamed from: l5.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: WindowInsetsRulers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\tR\u001f\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\n\u0010\u0015¨\u0006\u0019"}, d2 = {"Ll5/t;", "Ll5/r2;", "", "name", "", "rulers", "<init>", "(Ljava/lang/String;[Ll5/r2;)V", "toString", "()Ljava/lang/String;", "b", "Ljava/lang/String;", "getName", "c", "[Ll5/r2;", "getRulers", "()[Ll5/r2;", "Ll5/u1;", "d", "Ll5/u1;", "a", "()Ll5/u1;", "current", "e", "maximum", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2446t implements InterfaceC2441r2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2441r2[] rulers;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2452u1 current;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2452u1 maximum;

    public C2446t(String str, InterfaceC2441r2[] interfaceC2441r2Arr) {
        this.name = str;
        this.rulers = interfaceC2441r2Arr;
        InterfaceC2452u1.Companion companion = InterfaceC2452u1.INSTANCE;
        ArrayList arrayList = new ArrayList(interfaceC2441r2Arr.length);
        for (InterfaceC2441r2 interfaceC2441r2 : interfaceC2441r2Arr) {
            arrayList.add(interfaceC2441r2.getCurrent());
        }
        InterfaceC2452u1[] interfaceC2452u1Arr = (InterfaceC2452u1[]) arrayList.toArray(new InterfaceC2452u1[0]);
        this.current = C2459w1.b(companion, (InterfaceC2452u1[]) Arrays.copyOf(interfaceC2452u1Arr, interfaceC2452u1Arr.length));
        InterfaceC2452u1.Companion companion2 = InterfaceC2452u1.INSTANCE;
        InterfaceC2441r2[] interfaceC2441r2Arr2 = this.rulers;
        ArrayList arrayList2 = new ArrayList(interfaceC2441r2Arr2.length);
        for (InterfaceC2441r2 interfaceC2441r22 : interfaceC2441r2Arr2) {
            arrayList2.add(interfaceC2441r22.getMaximum());
        }
        InterfaceC2452u1[] interfaceC2452u1Arr2 = (InterfaceC2452u1[]) arrayList2.toArray(new InterfaceC2452u1[0]);
        this.maximum = C2459w1.b(companion2, (InterfaceC2452u1[]) Arrays.copyOf(interfaceC2452u1Arr2, interfaceC2452u1Arr2.length));
    }

    @Override // kotlin.InterfaceC2441r2
    /* JADX INFO: renamed from: a, reason: from getter */
    public InterfaceC2452u1 getCurrent() {
        return this.current;
    }

    @Override // kotlin.InterfaceC2441r2
    /* JADX INFO: renamed from: b, reason: from getter */
    public InterfaceC2452u1 getMaximum() {
        return this.maximum;
    }

    public String toString() {
        String str = this.name;
        return str == null ? n.J0(this.rulers, null, "innermostOf(", ")", 0, null, null, 57, null) : str;
    }
}
