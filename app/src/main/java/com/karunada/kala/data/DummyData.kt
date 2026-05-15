package com.karunada.kala.data

import com.karunada.kala.domain.model.ArtForm

data class CulturalEvent(
    val id: String,
    val title: String,
    val location: String,
    val date: String,
    val imageUrl: String = ""
)

object DummyData {
    val artForms = listOf(
        ArtForm(
            id = "1",
            name = "Yakshagana",
            category = "DANCE DRAMA",
            region = "Coastal Karnataka",
            description = "Yakshagana is a traditional theater form that combines dance, music, dialogue, costume, make-up, and stage techniques with a unique style and form.",
            imageUrl = "https://images.unsplash.com/photo-1626014303757-646637e96b34?auto=format&fit=crop&q=80&w=800"
        ),
        ArtForm(
            id = "2",
            name = "Dollu Kunitha",
            category = "FOLK DANCE",
            region = "North & Central Karnataka",
            description = "Dollu Kunitha is a major popular drum dance of Karnataka. It is a group dance that is named after the Dollu — the percussion instrument used in the dance.",
            imageUrl = "https://images.unsplash.com/photo-1598285517173-67756fdf19a4?auto=format&fit=crop&q=80&w=800"
        ),
        ArtForm(
            id = "3",
            name = "Channapatna Toys",
            category = "CRAFT",
            region = "Ramanagara District",
            description = "Channapatna toys are a particular form of wooden toys and dolls that are manufactured in the town of Channapatna. Known for their lacquer work and organic colors.",
            imageUrl = "https://images.unsplash.com/photo-1622396481328-9b1b78cdd9fd?auto=format&fit=crop&q=80&w=800"
        ),
        ArtForm(
            id = "4",
            name = "Ilkal Saree",
            category = "TEXTILE",
            region = "Bagalkot District",
            description = "Ilkal saree is a traditional form of saree which is a common female wear in India. Known for its distinct border and pallu styles.",
            imageUrl = "https://images.unsplash.com/photo-1583391733956-3750e0ff4e8b?auto=format&fit=crop&q=80&w=800"
        ),
        ArtForm(
            id = "5",
            name = "Mysore Paintings",
            category = "ART",
            region = "Mysore",
            description = "A classic South Indian painting style that evolved from the Vijayanagara times. Known for elegance, muted colors, and attention to detail.",
            imageUrl = "https://images.unsplash.com/photo-1579783902614-a3fb3927b6a5?auto=format&fit=crop&q=80&w=800"
        )
    )

    val events = listOf(
        CulturalEvent("1", "Hampi Utsav", "Vijayanagara", "NOV 03 - 05"),
        CulturalEvent("2", "Kambala", "Udupi", "DEC 12"),
        CulturalEvent("3", "Mysore Dasara", "Mysuru", "OCT 14 - 24"),
        CulturalEvent("4", "Rajyotsava Gala", "Bengaluru", "NOV 01")
    )
}
