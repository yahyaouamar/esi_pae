	public static void allGames() {
		List<Game> games = em.createNamedQuery("Game.findAll").getResultList();
		games.forEach( System.out::println );
	}
	
