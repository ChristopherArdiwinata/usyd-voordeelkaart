package d8;

import com.adyen.threeds2.R;
import d8.t;
import kotlin.Metadata;

/* JADX INFO: compiled from: Background.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Ld8/d;", "Ld8/t$b;", "a", "b", "Ld8/d$a;", "Ld8/d$b;", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface d extends t.b {

    /* JADX INFO: renamed from: d8.d$a, reason: from toString */
    /* JADX INFO: compiled from: Background.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Ld8/d$a;", "Ld8/d;", "Lr8/a;", "colorProvider", "<init>", "(Lr8/a;)V", "", "toString", "()Ljava/lang/String;", "b", "Lr8/a;", "()Lr8/a;", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class BackgroundModifier implements d {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final r8.a colorProvider;

        public BackgroundModifier(r8.a aVar) {
            this.colorProvider = aVar;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final r8.a getColorProvider() {
            return this.colorProvider;
        }

        public String toString() {
            return "BackgroundModifier(colorProvider=" + this.colorProvider + ')';
        }
    }

    /* JADX INFO: renamed from: d8.d$b, reason: from toString */
    /* JADX INFO: compiled from: Background.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000f\u001a\u00020\u000b8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0006\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0014"}, d2 = {"Ld8/d$b;", "Ld8/d;", "", "toString", "()Ljava/lang/String;", "Ld8/x;", "b", "Ld8/x;", "d", "()Ld8/x;", "imageProvider", "Lm8/e;", "c", "I", "()I", "contentScale", "Ld8/g;", "Ld8/g;", "()Ld8/g;", "colorFilter", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class BackgroundModifier implements d {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final x imageProvider;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final int contentScale;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final g colorFilter;

        /* JADX INFO: renamed from: b, reason: from getter */
        public final g getColorFilter() {
            return this.colorFilter;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getContentScale() {
            return this.contentScale;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final x getImageProvider() {
            return this.imageProvider;
        }

        public String toString() {
            return "BackgroundModifier(colorFilter=" + this.colorFilter + ", imageProvider=" + this.imageProvider + ", contentScale=" + ((Object) m8.e.i(this.contentScale)) + ')';
        }
    }
}
