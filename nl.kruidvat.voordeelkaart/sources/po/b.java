package po;

import com.fasterxml.jackson.core.i;

/* JADX INFO: compiled from: WritableTypeId.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f61771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class<?> f61772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f61773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f61774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f61775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f61776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f61777g;

    /* JADX INFO: compiled from: WritableTypeId.java */
    public enum a {
        WRAPPER_ARRAY,
        WRAPPER_OBJECT,
        METADATA_PROPERTY,
        PAYLOAD_PROPERTY,
        PARENT_PROPERTY;

        public boolean a() {
            return this == METADATA_PROPERTY || this == PAYLOAD_PROPERTY;
        }
    }

    public b(Object obj, i iVar) {
        this(obj, iVar, null);
    }

    public b(Object obj, i iVar, Object obj2) {
        this.f61771a = obj;
        this.f61773c = obj2;
        this.f61776f = iVar;
    }
}
