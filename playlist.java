public class playlist {
    private song head;

    // Tambah lagu di akhir playlist
    public void addSong(String title) {
        song newSong = new song(title);
        if (head == null) {
            head = newSong;
        } else {
            song current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newSong;
        }
    }

    // Tampilkan semua lagu
    public void displayPlaylist() {
        if (head == null) {
            System.out.println("Playlist kosong.");
            return;
        }
        System.out.println("🎵 vibin :");
        song current = head;
        while (current != null) {
            System.out.println("- " + current.title);
            current = current.next;
        }
    }

    public static void main(String[] args) {
        playlist p = new playlist();
        p.addSong("Adele - Don't You Remember");
        p.addSong("James Arthur - A Thousand Years");
        p.addSong("Alphaville - Forever Young");
        p.addSong("Ed Sheeran - Thinking Out Loud");

        p.displayPlaylist();
    }
}



