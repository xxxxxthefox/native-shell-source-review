package a.a.a.a.a;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f158a;
    private final int b;

    public d(Object obj) {
        this.b = System.identityHashCode(obj);
        this.f158a = obj;
    }

    public int hashCode() {
        return this.b;
    }

    public boolean equals(Object other) {
        if (!(other instanceof d)) {
            return false;
        }
        d dVar = (d) other;
        return this.b == dVar.b && this.f158a == dVar.f158a;
    }
}
