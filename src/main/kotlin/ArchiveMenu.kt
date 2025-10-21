class ArchiveMenu(archives: List<Models.Archive>) : Menu<Models.Archive>(archives, "Список архивов:") {
    override fun getDisplayName(item: Models.Archive) = item.name
    override fun createItem(): Boolean {
        print("Введите название архива: ")
        val name = scanner.nextLine().trim()
        when {
            name.isEmpty() -> showError("Название не может быть пустым")
            else -> {
                items as MutableList
                items.add(Models.Archive(name))
                println("Архив '$name' создан")
            }
        }
        return true
    }

    override fun selectItem(item: Models.Archive): Boolean {
        NoteMenu(item.notes).show()
        return true
    }
}