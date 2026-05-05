package dt;

/* JADX INFO: compiled from: Hashing.java */
/* JADX INFO: loaded from: classes4.dex */
final class i {
    static int a(int i11) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i11) * (-862048943)), 15)) * 461845907);
    }

    static int b(Object obj) {
        return a(obj == null ? 0 : obj.hashCode());
    }
}
