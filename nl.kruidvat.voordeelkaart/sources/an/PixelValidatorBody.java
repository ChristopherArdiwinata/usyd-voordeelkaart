package an;

import com.adyen.threeds2.R;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: an.a, reason: from toString */
/* JADX INFO: compiled from: PixelValidatorBody.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0080\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u0013R%\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001c\u001a\u0004\b+\u0010\u0013R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001c\u001a\u0004\b-\u0010\u0013R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\u001c\u001a\u0004\b/\u0010\u0013R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010\u001c\u001a\u0004\b1\u0010\u0013R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u00066"}, d2 = {"Lan/a;", "", "", "source", "protocol", "host", "port", "query", "", "params", "file", "hash", "path", "relative", "", "segments", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getSource", "b", "getProtocol", "c", "getHost", "d", "getPort", "e", "getQuery", "f", "Ljava/util/Map;", "getParams", "()Ljava/util/Map;", "g", "getFile", "h", "getHash", "i", "getPath", "j", "getRelative", "k", "Ljava/util/List;", "getSegments", "()Ljava/util/List;", "discovery-android-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PixelValidatorBody {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String source;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String protocol;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String host;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String port;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String query;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Map<String, String> params;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String file;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final String hash;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final String path;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final String relative;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> segments;

    public PixelValidatorBody(String source, String protocol, String host, String port, String query, Map<String, String> params, String file, String hash, String path, String relative, List<String> segments) {
        s.i(source, "source");
        s.i(protocol, "protocol");
        s.i(host, "host");
        s.i(port, "port");
        s.i(query, "query");
        s.i(params, "params");
        s.i(file, "file");
        s.i(hash, "hash");
        s.i(path, "path");
        s.i(relative, "relative");
        s.i(segments, "segments");
        this.source = source;
        this.protocol = protocol;
        this.host = host;
        this.port = port;
        this.query = query;
        this.params = params;
        this.file = file;
        this.hash = hash;
        this.path = path;
        this.relative = relative;
        this.segments = segments;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixelValidatorBody)) {
            return false;
        }
        PixelValidatorBody pixelValidatorBody = (PixelValidatorBody) other;
        return s.e(this.source, pixelValidatorBody.source) && s.e(this.protocol, pixelValidatorBody.protocol) && s.e(this.host, pixelValidatorBody.host) && s.e(this.port, pixelValidatorBody.port) && s.e(this.query, pixelValidatorBody.query) && s.e(this.params, pixelValidatorBody.params) && s.e(this.file, pixelValidatorBody.file) && s.e(this.hash, pixelValidatorBody.hash) && s.e(this.path, pixelValidatorBody.path) && s.e(this.relative, pixelValidatorBody.relative) && s.e(this.segments, pixelValidatorBody.segments);
    }

    public int hashCode() {
        return (((((((((((((((((((this.source.hashCode() * 31) + this.protocol.hashCode()) * 31) + this.host.hashCode()) * 31) + this.port.hashCode()) * 31) + this.query.hashCode()) * 31) + this.params.hashCode()) * 31) + this.file.hashCode()) * 31) + this.hash.hashCode()) * 31) + this.path.hashCode()) * 31) + this.relative.hashCode()) * 31) + this.segments.hashCode();
    }

    public String toString() {
        return "PixelValidatorBody(source=" + this.source + ", protocol=" + this.protocol + ", host=" + this.host + ", port=" + this.port + ", query=" + this.query + ", params=" + this.params + ", file=" + this.file + ", hash=" + this.hash + ", path=" + this.path + ", relative=" + this.relative + ", segments=" + this.segments + ")";
    }
}
