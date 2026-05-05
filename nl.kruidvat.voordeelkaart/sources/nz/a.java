package nz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import pz.a;
import qz.i0;

/* JADX INFO: compiled from: GandalfComponentInteraction.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\nB\u0019\b\u0004\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bR\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0001\u0014¨\u0006\u0015"}, d2 = {"Lnz/a;", "Lpz/a;", "G", "", "component", "", "index", "<init>", "(Lpz/a;I)V", "", "a", "()Ljava/lang/String;", "toString", "Lpz/a;", "getComponent", "()Lpz/a;", "b", "I", "getIndex", "()I", "Lnz/a$a;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class a<G extends pz.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final G component;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: nz.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GandalfComponentInteraction.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lnz/a$a;", "Lnz/a;", "Lqz/i0;", "component", "", "index", "", "url", "<init>", "(Lqz/i0;ILjava/lang/String;)V", "c", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0864a extends a<i0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0864a(i0 component, int i11, String str) {
            super(component, i11, null);
            s.i(component, "component");
            this.url = str;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getUrl() {
            return this.url;
        }
    }

    public /* synthetic */ a(pz.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, i11);
    }

    protected String a() {
        return null;
    }

    public String toString() {
        String str = "Component: " + this.component.d() + "\nId: " + this.component.e() + "\nAction: " + getClass().getSimpleName() + "\nIndex: " + this.index;
        String strA = a();
        if (strA == null) {
            return str;
        }
        return str + "\nExtra: " + strA;
    }

    private a(G g11, int i11) {
        this.component = g11;
        this.index = i11;
    }
}
