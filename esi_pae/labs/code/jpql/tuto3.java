	@NamedQuery (
		name = "Game.findWon", 
		query = "SELECT g FROM Game g WHERE g.won=true" )
