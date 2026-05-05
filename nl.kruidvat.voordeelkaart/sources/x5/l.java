package x5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import x5.e;

/* JADX INFO: compiled from: LinkAnnotation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0002\t\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lx5/l;", "Lx5/e$a;", "<init>", "()V", "Lx5/m;", "a", "()Lx5/m;", "linkInteractionListener", "Lx5/t3;", "b", "()Lx5/t3;", "styles", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class l implements e.a {

    /* JADX INFO: compiled from: LinkAnnotation.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u0016\u0010\u001d¨\u0006\u001e"}, d2 = {"Lx5/l$a;", "Lx5/l;", "", "tag", "Lx5/t3;", "styles", "Lx5/m;", "linkInteractionListener", "<init>", "(Ljava/lang/String;Lx5/t3;Lx5/m;)V", "c", "(Ljava/lang/String;Lx5/t3;Lx5/m;)Lx5/l$a;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "e", "b", "Lx5/t3;", "()Lx5/t3;", "Lx5/m;", "()Lx5/m;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String tag;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final t3 styles;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final m linkInteractionListener;

        public a(String str, t3 t3Var, m mVar) {
            super(null);
            this.tag = str;
            this.styles = t3Var;
            this.linkInteractionListener = mVar;
        }

        public static /* synthetic */ a d(a aVar, String str, t3 t3Var, m mVar, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = aVar.tag;
            }
            if ((i11 & 2) != 0) {
                t3Var = aVar.getStyles();
            }
            if ((i11 & 4) != 0) {
                mVar = aVar.getLinkInteractionListener();
            }
            return aVar.c(str, t3Var, mVar);
        }

        @Override // x5.l
        /* JADX INFO: renamed from: a, reason: from getter */
        public m getLinkInteractionListener() {
            return this.linkInteractionListener;
        }

        @Override // x5.l
        /* JADX INFO: renamed from: b, reason: from getter */
        public t3 getStyles() {
            return this.styles;
        }

        public final a c(String tag, t3 styles, m linkInteractionListener) {
            return new a(tag, styles, linkInteractionListener);
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return kotlin.jvm.internal.s.e(this.tag, aVar.tag) && kotlin.jvm.internal.s.e(getStyles(), aVar.getStyles()) && kotlin.jvm.internal.s.e(getLinkInteractionListener(), aVar.getLinkInteractionListener());
        }

        public int hashCode() {
            int iHashCode = this.tag.hashCode() * 31;
            t3 styles = getStyles();
            int iHashCode2 = (iHashCode + (styles != null ? styles.hashCode() : 0)) * 31;
            m linkInteractionListener = getLinkInteractionListener();
            return iHashCode2 + (linkInteractionListener != null ? linkInteractionListener.hashCode() : 0);
        }

        public String toString() {
            return "LinkAnnotation.Clickable(tag=" + this.tag + ')';
        }
    }

    public /* synthetic */ l(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract m getLinkInteractionListener();

    /* JADX INFO: renamed from: b */
    public abstract t3 getStyles();

    private l() {
    }

    /* JADX INFO: compiled from: LinkAnnotation.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u0016\u0010\u001d¨\u0006\u001e"}, d2 = {"Lx5/l$b;", "Lx5/l;", "", "url", "Lx5/t3;", "styles", "Lx5/m;", "linkInteractionListener", "<init>", "(Ljava/lang/String;Lx5/t3;Lx5/m;)V", "c", "(Ljava/lang/String;Lx5/t3;Lx5/m;)Lx5/l$b;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "e", "b", "Lx5/t3;", "()Lx5/t3;", "Lx5/m;", "()Lx5/m;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String url;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final t3 styles;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final m linkInteractionListener;

        public b(String str, t3 t3Var, m mVar) {
            super(null);
            this.url = str;
            this.styles = t3Var;
            this.linkInteractionListener = mVar;
        }

        public static /* synthetic */ b d(b bVar, String str, t3 t3Var, m mVar, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = bVar.url;
            }
            if ((i11 & 2) != 0) {
                t3Var = bVar.getStyles();
            }
            if ((i11 & 4) != 0) {
                mVar = bVar.getLinkInteractionListener();
            }
            return bVar.c(str, t3Var, mVar);
        }

        @Override // x5.l
        /* JADX INFO: renamed from: a, reason: from getter */
        public m getLinkInteractionListener() {
            return this.linkInteractionListener;
        }

        @Override // x5.l
        /* JADX INFO: renamed from: b, reason: from getter */
        public t3 getStyles() {
            return this.styles;
        }

        public final b c(String url, t3 styles, m linkInteractionListener) {
            return new b(url, styles, linkInteractionListener);
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return kotlin.jvm.internal.s.e(this.url, bVar.url) && kotlin.jvm.internal.s.e(getStyles(), bVar.getStyles()) && kotlin.jvm.internal.s.e(getLinkInteractionListener(), bVar.getLinkInteractionListener());
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            t3 styles = getStyles();
            int iHashCode2 = (iHashCode + (styles != null ? styles.hashCode() : 0)) * 31;
            m linkInteractionListener = getLinkInteractionListener();
            return iHashCode2 + (linkInteractionListener != null ? linkInteractionListener.hashCode() : 0);
        }

        public String toString() {
            return "LinkAnnotation.Url(url=" + this.url + ')';
        }

        public /* synthetic */ b(String str, t3 t3Var, m mVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i11 & 2) != 0 ? null : t3Var, (i11 & 4) != 0 ? null : mVar);
        }
    }
}
