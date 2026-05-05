package xh;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ol.c0;
import ol.e;
import ol.f;
import ol.h;
import ol.j;

/* JADX INFO: compiled from: IssuerListViewProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0006\bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lxh/b;", "Lol/j;", "Lol/c0;", "viewProvider", "<init>", "(Lol/c0;)V", "a", "Lol/c0;", "b", "()Lol/c0;", "Lxh/b$a;", "Lxh/b$b;", "issuer-list_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c0 viewProvider;

    /* JADX INFO: compiled from: IssuerListViewProvider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lxh/b$a;", "Lxh/b;", "<init>", "()V", "issuer-list_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f87444b = new a();

        /* JADX WARN: Multi-variable type inference failed */
        private a() {
            super(null, 1, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: xh.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IssuerListViewProvider.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lxh/b$b;", "Lxh/b;", "Lol/e;", "<init>", "()V", "", "c", "I", "a", "()I", "buttonTextResId", "issuer-list_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C1293b extends b implements ol.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C1293b f87445b = new C1293b();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private static final int buttonTextResId = f.INSTANCE.a();

        /* JADX WARN: Multi-variable type inference failed */
        private C1293b() {
            super(null, 1, 0 == true ? 1 : 0);
        }

        @Override // ol.f
        /* JADX INFO: renamed from: a */
        public int getButtonTextResId() {
            return buttonTextResId;
        }

        @Override // ol.f
        public h c() {
            return e.a.a(this);
        }
    }

    public /* synthetic */ b(c0 c0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0Var);
    }

    @Override // ol.j
    /* JADX INFO: renamed from: b, reason: from getter */
    public c0 getViewProvider() {
        return this.viewProvider;
    }

    private b(c0 c0Var) {
        this.viewProvider = c0Var;
    }

    public /* synthetic */ b(c0 c0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? d.f87447a : c0Var, null);
    }
}
