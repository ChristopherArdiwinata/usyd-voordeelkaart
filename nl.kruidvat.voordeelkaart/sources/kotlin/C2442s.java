package kotlin;

import com.adyen.threeds2.R;
import kotlin.C2433p2;
import kotlin.C2438r;
import kotlin.Metadata;
import kotlin.collections.n;

/* JADX INFO: renamed from: l5.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RectRulers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\t\u0010\u0014R\u001a\u0010\u0017\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\f\u0010\u000fR\u001a\u0010\u0019\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u001a"}, d2 = {"Ll5/s;", "Ll5/u1;", "", "rulers", "<init>", "([Ll5/u1;)V", "", "toString", "()Ljava/lang/String;", "b", "[Ll5/u1;", "Ll5/p2;", "c", "Ll5/p2;", "a", "()Ll5/p2;", "left", "Ll5/r;", "d", "Ll5/r;", "()Ll5/r;", "top", "e", "right", "f", "bottom", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2442s implements InterfaceC2452u1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2452u1[] rulers;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C2433p2 left;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final C2438r top;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final C2433p2 right;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final C2438r bottom;

    public C2442s(InterfaceC2452u1[] interfaceC2452u1Arr) {
        this.rulers = interfaceC2452u1Arr;
        C2433p2.Companion companion = C2433p2.INSTANCE;
        int length = interfaceC2452u1Arr.length;
        C2433p2[] c2433p2Arr = new C2433p2[length];
        for (int i11 = 0; i11 < length; i11++) {
            c2433p2Arr[i11] = this.rulers[i11].getLeft();
        }
        this.left = companion.b(c2433p2Arr);
        C2438r.Companion companion2 = C2438r.INSTANCE;
        int length2 = this.rulers.length;
        C2438r[] c2438rArr = new C2438r[length2];
        for (int i12 = 0; i12 < length2; i12++) {
            c2438rArr[i12] = this.rulers[i12].getTop();
        }
        this.top = companion2.a(c2438rArr);
        C2433p2.Companion companion3 = C2433p2.INSTANCE;
        int length3 = this.rulers.length;
        C2433p2[] c2433p2Arr2 = new C2433p2[length3];
        for (int i13 = 0; i13 < length3; i13++) {
            c2433p2Arr2[i13] = this.rulers[i13].getRight();
        }
        this.right = companion3.c(c2433p2Arr2);
        C2438r.Companion companion4 = C2438r.INSTANCE;
        int length4 = this.rulers.length;
        C2438r[] c2438rArr2 = new C2438r[length4];
        for (int i14 = 0; i14 < length4; i14++) {
            c2438rArr2[i14] = this.rulers[i14].getBottom();
        }
        this.bottom = companion4.b(c2438rArr2);
    }

    @Override // kotlin.InterfaceC2452u1
    /* JADX INFO: renamed from: a, reason: from getter */
    public C2433p2 getLeft() {
        return this.left;
    }

    @Override // kotlin.InterfaceC2452u1
    /* JADX INFO: renamed from: b, reason: from getter */
    public C2438r getTop() {
        return this.top;
    }

    @Override // kotlin.InterfaceC2452u1
    /* JADX INFO: renamed from: c, reason: from getter */
    public C2433p2 getRight() {
        return this.right;
    }

    @Override // kotlin.InterfaceC2452u1
    /* JADX INFO: renamed from: d, reason: from getter */
    public C2438r getBottom() {
        return this.bottom;
    }

    public String toString() {
        return n.J0(this.rulers, null, "innermostOf(", ")", 0, null, null, 57, null);
    }
}
